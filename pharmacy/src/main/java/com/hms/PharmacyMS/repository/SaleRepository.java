package com.hms.PharmacyMS.repository;

import com.hms.PharmacyMS.dto.SaleDTO;
import com.hms.PharmacyMS.entity.Sale;
import com.hms.PharmacyMS.exception.HmsException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SaleRepository extends JpaRepository<Sale,Long> {

    Boolean existsByPrescriptionId(Long prescriptionId);

    Optional<Sale> findByPrescriptionId(Long prescriptionId);

}
