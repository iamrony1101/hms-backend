package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.SaleItemDTO;
import com.hms.PharmacyMS.entity.SaleItem;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.repository.SaleItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleItemServiceImpl implements SaleItemService {

    private final SaleItemRepository saleItemRepository;
    private final MedicineInventoryService medicineInventoryService;

    @Override
    public Long createSaleItem(SaleItemDTO saleItemDTO) throws HmsException {
        return saleItemRepository.save(saleItemDTO.toEntity()).getId();
    }

    @Override
    public void createMultipleSaleItem(Long saleId, Long medicineId, List<SaleItemDTO> saleItemDTOS) throws HmsException {
        saleItemDTOS.stream().map((x)-> {
            x.setSaleId(saleId);
            x.setMedicineId(medicineId);
            return x.toEntity();

        }).forEach(saleItemRepository::save);

    }

    @Override
    public String updateSaleItem(SaleItemDTO saleItemDTO) throws HmsException {
        SaleItem existingSaleItem = saleItemRepository.findById(saleItemDTO.getId()).orElseThrow(()-> new HmsException("Sale item not found"));
        existingSaleItem.setQuantity(saleItemDTO.getQuantity());
        existingSaleItem.setUnitPrice(saleItemDTO.getUnitPrice());
        saleItemRepository.save(existingSaleItem);
        return "Item Update successfully";
    }

    @Override
    public void createSaleItems(Long saleId, List<SaleItemDTO> saleItemDTOs) throws HmsException {

        saleItemDTOs.stream().map((x)-> {
            x.setSaleId(saleId);
            return x.toEntity();
        }).forEach(saleItemRepository::save);
    }

    @Override
    public List<SaleItemDTO> getSaleItemsBySaleId(Long saleId) throws HmsException {
        return saleItemRepository.findBySaleId(saleId).stream()
                .map(SaleItem::toDTO).toList();
    }

    @Override
    public SaleItemDTO getSaleItem(Long id) throws HmsException {
        return saleItemRepository.findById(id).map(SaleItem::toDTO)
                .orElseThrow(()-> new HmsException("Sale Item Not Found"));
    }
}
