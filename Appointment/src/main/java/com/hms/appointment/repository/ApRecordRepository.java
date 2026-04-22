package com.hms.appointment.repository;

import com.hms.appointment.dto.RecordDetails;
import com.hms.appointment.entity.ApRecord;
import org.hibernate.Internal;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApRecordRepository extends CrudRepository<ApRecord, Long> {

    Optional<ApRecord> findByAppointment_Id(Long appointmentId);
    List<ApRecord> findByPatientId(Long patientId);

    Boolean existsByAppointment_Id(Long appointmentId);
}
