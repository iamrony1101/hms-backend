package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.MedicineDTO;
import com.hms.PharmacyMS.exception.HmsException;

import java.util.List;

public interface MedicineService {

    public Long addMedicine(MedicineDTO medicineDTO) throws HmsException;
    public MedicineDTO findById(Long id) throws HmsException;
    public void updateMedicine(MedicineDTO medicineDTO) throws HmsException;
    public List<MedicineDTO> getAllMedicine();
    public Integer getStockById(Long id) throws HmsException;
    public Integer addStock(Long id, Integer quantity) throws HmsException;
    public Integer removeStock(Long id, Integer quantity) throws HmsException;
}
