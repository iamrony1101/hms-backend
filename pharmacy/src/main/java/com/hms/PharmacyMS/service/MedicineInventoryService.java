package com.hms.PharmacyMS.service;

import com.hms.PharmacyMS.dto.MedicineInventoryDTO;
import com.hms.PharmacyMS.exception.HmsException;

import java.util.List;

public interface MedicineInventoryService {

    public Long addMedicine(MedicineInventoryDTO medicineInventoryDTO) throws HmsException;
    public MedicineInventoryDTO getMedicineInventoryById(Long id) throws HmsException;
    public MedicineInventoryDTO updateMedicine(MedicineInventoryDTO medicineInventoryDTO) throws HmsException;
    String sellStock(Long medicineId, Integer quantity) throws HmsException;
    public String deleteMedicineById(Long id);
    public List<MedicineInventoryDTO> getAllMedicineInventory();
    public void deleteExpiredMedicines() throws HmsException;
}
