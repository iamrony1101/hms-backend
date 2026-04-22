package com.hms.appointment.repository;

import com.hms.appointment.entity.Prescription;
import com.hms.appointment.exception.HmsException;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrescriptionRepository extends CrudRepository<Prescription, Long> {

    Optional<Prescription> findByAppointment_Id(Long appointmentId) throws HmsException;

    List<Prescription> findAllByPatientId(Long patientId) throws HmsException;

    @Query("Select p.id from Prescription p where p.patientId=?1")
    List<Long> findAllPreIdsByPatient(Long patientId);

}
