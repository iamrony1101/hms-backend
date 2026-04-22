package com.hms.PharmacyMS.repository;

import com.hms.PharmacyMS.dto.StockStatus;
import com.hms.PharmacyMS.entity.MedicineInventory;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicineInventoryRepository extends CrudRepository<MedicineInventory,Long> {

    List<MedicineInventory> findByExpiryDateBefore(LocalDate date);

    List<MedicineInventory> findByMedicine_IdAndExpiryDateAfterAndQuantityGreaterThanAndStatusOrderByExpiryDateAsc(Long medicineId,
                                                                                                                           LocalDate data,
                                                                                                                           Integer quantity,
                                                                                                                           StockStatus status);


}
