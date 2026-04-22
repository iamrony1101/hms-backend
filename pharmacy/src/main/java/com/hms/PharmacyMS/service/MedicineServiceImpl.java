package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.MedicineDTO;
import com.hms.PharmacyMS.entity.Medicine;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MedicineServiceImpl implements MedicineService{

    @Autowired
    private MedicineRepository medicineRepository;


    @Override
    public Long addMedicine(MedicineDTO medicineDTO) throws HmsException {

     Optional<Medicine> existingMedicine = medicineRepository.findByNameIgnoreCaseAndDosageIgnoreCase(medicineDTO.getName(), medicineDTO.getDosage());
     if(existingMedicine.isPresent()){
         throw new HmsException("Medicine already exist");
     }
        medicineDTO.setStock(0);
        medicineDTO.setCreatedAt(LocalDateTime.now());
        return medicineRepository.save(medicineDTO.toEntity()).getId();
    }

    @Override
    public MedicineDTO findById(Long id) throws HmsException {
        return medicineRepository.findById(id).orElseThrow(()->
                new HmsException("Medicine does not found")).toDto();
    }

    @Override
    public void updateMedicine(MedicineDTO medicineDTO) throws HmsException {
        Medicine existingMedicine = medicineRepository.findById(medicineDTO.getId())
                .orElseThrow(()-> new HmsException("Medicine not found"));

        if(!(medicineDTO.getName().equalsIgnoreCase(existingMedicine.getName())
                && medicineDTO.getDosage().equalsIgnoreCase(existingMedicine.getDosage())))
        {
            Optional<Medicine> optional = medicineRepository.findByNameIgnoreCaseAndDosageIgnoreCase(medicineDTO.getName(), medicineDTO.getDosage());
            if(optional.isPresent()){
                throw new HmsException("Medicine already exist");
            }

        }
        existingMedicine.setName(medicineDTO.getName());
        existingMedicine.setDosage(medicineDTO.getDosage());
        existingMedicine.setCategory(medicineDTO.getCategory());
        existingMedicine.setType(medicineDTO.getType());
        existingMedicine.setManufacturer(medicineDTO.getManufacturer());
        existingMedicine.setUnitPrice(medicineDTO.getUnitPrice());

        medicineRepository.save(existingMedicine);
    }

    @Override
    public List<MedicineDTO> getAllMedicine() {
        return ((List<Medicine>) medicineRepository.findAll()).stream()
                .map(Medicine::toDto).toList() ;
    }

    @Override
    public Integer getStockById(Long id) throws HmsException {
        return medicineRepository.findStockById(id).orElseThrow(()->
                new HmsException("Medicine not found"));
    }

    @Override
    public Integer addStock(Long id, Integer quantity) throws HmsException {

        Medicine medicine = medicineRepository.findById(id).orElseThrow(()->
                new HmsException("Medicine not found"));
        medicine.setStock(medicine.getStock() !=null ? medicine.getStock() + quantity : quantity );
        medicineRepository.save(medicine);
        return medicine.getStock();
    }

    @Override
    public Integer removeStock(Long id, Integer quantity) throws HmsException {

        Medicine medicine = medicineRepository.findById(id).orElseThrow(()->
                new HmsException("Medicine not found"));

        medicine.setStock(medicine.getStock() != null ? medicine.getStock() - quantity :0 );

       medicineRepository.save(medicine);
        return medicine.getStock();
    }
}
