package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.SaleDTO;
import com.hms.PharmacyMS.dto.SaleRequest;
import com.hms.PharmacyMS.exception.HmsException;

import java.util.List;


public interface SaleService {


    Long createSale(SaleRequest saleDTO) throws HmsException;
    String updateSale(SaleDTO saleDTO) throws HmsException;
    SaleDTO getSaleById(Long id)throws HmsException;
    SaleDTO getSaleByPrescriptionId(Long prescriptionId) throws HmsException;
    List<SaleDTO> getAllSales() throws HmsException;


}
