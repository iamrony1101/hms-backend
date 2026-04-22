package com.hms.Profile.repository;

import com.hms.Profile.dto.DoctorDropdown;
import com.hms.Profile.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    Optional<Doctor> findByEmail(String email);
    Optional<Doctor> findByLicenseNo(String licenseNo);

    @Query("SELECT d.id As id, d.name AS name FROM Doctor d")
    List<DoctorDropdown> findAllDoctorsDropdowns();

    @Query("SELECT d.id AS id, d.name AS name FROM Doctor d WHERE d.id in ?1")
    List<DoctorDropdown> findAllDoctorDropdownsByIds(List<Long> ids);

}
