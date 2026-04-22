package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.MedicineInventoryDTO;
import com.hms.PharmacyMS.dto.StockStatus;
import com.hms.PharmacyMS.entity.MedicineInventory;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.repository.MedicineInventoryRepository;
import com.hms.PharmacyMS.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MedicineInventoryServiceImpl implements MedicineInventoryService {

    @Autowired
    private MedicineInventoryRepository medicineInventoryRepository;

    @Autowired
    private MedicineService medicineService;

    @Override
    public Long addMedicine(MedicineInventoryDTO medicineInventoryDTO) throws HmsException {
        medicineInventoryDTO.setAddedDate(LocalDate.now());
        medicineInventoryDTO.setInitialQuantity(medicineInventoryDTO.getQuantity());
        medicineInventoryDTO.setStatus(StockStatus.ACTIVE);
        return medicineInventoryRepository.save(medicineInventoryDTO.toEntity()).getId();
    }

    @Override
    public MedicineInventoryDTO getMedicineInventoryById(Long id) throws HmsException {
        return medicineInventoryRepository.findById(id).orElseThrow(()->
                new HmsException("Medicine Inventory not found")).toDTO();
    }

    @Override
    public MedicineInventoryDTO updateMedicine(MedicineInventoryDTO medicineInventoryDTO) throws HmsException {

        MedicineInventory existingInventory = medicineInventoryRepository.findById(medicineInventoryDTO.getId()).orElseThrow(()-> new HmsException("Medicine Inventory not found "));
        existingInventory.setBatchNo(medicineInventoryDTO.getBatchNo());
        existingInventory.setBatchNo(medicineInventoryDTO.getBatchNo());

        if(existingInventory.getInitialQuantity() < medicineInventoryDTO.getQuantity()){
            medicineService.addStock(medicineInventoryDTO.getMedicineId(),
                   medicineInventoryDTO.getQuantity() - existingInventory.getInitialQuantity());
        } else if (existingInventory.getInitialQuantity() > medicineInventoryDTO.getQuantity() ) {
                medicineService.removeStock(medicineInventoryDTO.getMedicineId(),
                        existingInventory.getInitialQuantity() - medicineInventoryDTO.getQuantity());
        }

        existingInventory.setQuantity(medicineInventoryDTO.getQuantity());
        existingInventory.setInitialQuantity(medicineInventoryDTO.getQuantity());
        existingInventory.setExpiryDate(medicineInventoryDTO.getExpiryDate());

        return medicineInventoryRepository.save(existingInventory).toDTO();
    }

    @Override
    @Transactional
    public String sellStock(Long medicineId, Integer quantity) throws HmsException {
      List<MedicineInventory> inventories = medicineInventoryRepository.findByMedicine_IdAndExpiryDateAfterAndQuantityGreaterThanAndStatusOrderByExpiryDateAsc(
              medicineId,
              LocalDate.now(),
              0,
              StockStatus.ACTIVE);



      if(inventories.isEmpty()){
          throw new HmsException("OUT_OF_STOCK");
      }

      StringBuilder batchDetails = new StringBuilder();
      int remainingQuantity = quantity;
      for(MedicineInventory inventory : inventories){
          if(remainingQuantity <= 0){
              break;
          }
          int availableQuantity = inventory.getQuantity();
          if(availableQuantity <= remainingQuantity) {
              batchDetails.append(String.format("Batch %s: %d units\n",
                      inventory.getBatchNo(), availableQuantity));
              remainingQuantity -= availableQuantity;
              inventory.setQuantity(0);
              inventory.setStatus(StockStatus.EXPIRED);
          }
          else{
              batchDetails.append(String.format("Batch %s: %d units\n",
                      inventory.getBatchNo(), availableQuantity));
              inventory.setQuantity(availableQuantity-remainingQuantity);
              remainingQuantity=0;
          }
        }

      if(remainingQuantity>0){
          throw new HmsException("Insufficient_stock");
      }
      medicineService.removeStock(medicineId,quantity);
        medicineInventoryRepository.saveAll(inventories);
        return batchDetails.toString();
    }

    @Override
    public String deleteMedicineById(Long id) {
        medicineInventoryRepository.deleteById(id);
        return "Medicine Inventory deleted successfully" ;

    }

    @Override
    public List<MedicineInventoryDTO> getAllMedicineInventory() {
        return ((List<MedicineInventory>) medicineInventoryRepository.findAll()).stream()
                .map(MedicineInventory::toDTO).toList();
    }

    private void markExpired(List<MedicineInventory> inventories) throws HmsException{
        for(MedicineInventory inventory : inventories){
            inventory.setStatus(StockStatus.EXPIRED);
        }
        medicineInventoryRepository.saveAll(inventories);
    }

    @Override
    @Scheduled(cron = "0 50 07 * * ?")
    public void deleteExpiredMedicines() throws HmsException {
        System.out.println("Deleting expired Medicine");
        List<MedicineInventory> expiredMedicine = medicineInventoryRepository.findByExpiryDateBefore(LocalDate.now());

        for(MedicineInventory medicine : expiredMedicine ) {
            medicineService.removeStock(medicine.getMedicine().getId(),
                    medicine.getQuantity());
        }
        this.markExpired(expiredMedicine);
    }



}
