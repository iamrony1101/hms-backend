package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.SaleItemDTO;
import com.hms.PharmacyMS.exception.HmsException;

import java.util.List;

public interface SaleItemService {

    Long createSaleItem(  SaleItemDTO saleItemDTO) throws HmsException;
    void createMultipleSaleItem(Long saleId, Long medicineId, List<SaleItemDTO> saleItemDTOS ) throws HmsException;
    String updateSaleItem(SaleItemDTO saleItemDTO) throws HmsException;
    void createSaleItems(Long saleId, List<SaleItemDTO> saleItemDTOs) throws HmsException;
    List<SaleItemDTO> getSaleItemsBySaleId(Long saleId) throws HmsException;

    SaleItemDTO getSaleItem(Long id) throws HmsException;


}
