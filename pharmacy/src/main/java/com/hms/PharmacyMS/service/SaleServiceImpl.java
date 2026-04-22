package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.SaleDTO;
import com.hms.PharmacyMS.dto.SaleItemDTO;
import com.hms.PharmacyMS.dto.SaleRequest;
import com.hms.PharmacyMS.entity.Sale;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService{

    private final SaleRepository saleRepository;
    private final SaleItemService saleItemService;
    private final MedicineInventoryService medicineInventoryService;

    @Override
    @Transactional
    public Long createSale(SaleRequest dto) throws HmsException {
        if(dto.getPrescriptionId() != null && saleRepository.existsByPrescriptionId(dto.getPrescriptionId())){
            throw new HmsException(("Sale Already exists"));
        }

        for(SaleItemDTO saleItem:dto.getSaleItems()){
            saleItem.setBatchNo(medicineInventoryService.sellStock(
                    saleItem.getMedicineId()
                    ,saleItem.getQuantity()));
        }

        Sale sale = new Sale(null, dto.getPrescriptionId(), dto.getBuyerName(), dto.getBuyerContact(),LocalDateTime.now(), dto.getTotalAmount());
        sale= saleRepository.save(sale);
          saleItemService.createSaleItems(sale.getId(), dto.getSaleItems());

          return sale.getId();
    }



    @Override
    public String updateSale(SaleDTO saleDTO) throws HmsException {

        Sale sale = saleRepository.findById(saleDTO.getId())
                .orElseThrow(() -> new HmsException("Sale not found"));

        sale.setSaleDate(saleDTO.getSaleDate());
        sale.setTotalAmount(saleDTO.getTotalAmount());
        saleRepository.save(sale);
        return "Updated Successfully";
    }

    @Override
    public SaleDTO getSaleById(Long id) throws HmsException {
        return saleRepository.findById(id)
                .orElseThrow(()-> new HmsException
                        ("Sales doesn't exist with id: "+id)).toDTO();


    }

    @Override
    public SaleDTO getSaleByPrescriptionId(Long prescriptionId) throws HmsException {
        return saleRepository.findByPrescriptionId(prescriptionId).orElseThrow(() ->
                new HmsException("Sale not found")).toDTO();
    }

    @Override
    public List<SaleDTO> getAllSales() throws HmsException {
        return ((List<Sale>)
                saleRepository.findAll()).stream().map(Sale::toDTO).toList();
    }


}
