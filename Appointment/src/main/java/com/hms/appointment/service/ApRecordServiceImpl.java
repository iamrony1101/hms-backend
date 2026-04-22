package com.hms.appointment.service;

import com.hms.appointment.clients.ProfileClient;
import com.hms.appointment.dto.ApRecordDTO;
import com.hms.appointment.dto.DoctorName;
import com.hms.appointment.dto.RecordDetails;
import com.hms.appointment.entity.ApRecord;
import com.hms.appointment.entity.Appointment;
import com.hms.appointment.exception.HmsException;
import com.hms.appointment.repository.ApRecordRepository;
import com.hms.appointment.utility.StringListConverter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ApRecordServiceImpl implements ApRecordService{

    public final ApRecordRepository apRecordRepository;
    private final ProfileClient profileClient;
    private final PrescriptionService prescriptionService;

    @Override
    public Long createApRecord(ApRecordDTO request) throws HmsException {
        Optional<ApRecord> existingRecord = apRecordRepository.findByAppointment_Id(request.getAppointmentId());

        ApRecord record;

        if(existingRecord.isPresent()) {
            // 🔥 UPDATE FLOW
            record = existingRecord.get();

            record.setSymptoms(StringListConverter.convertListToString(request.getSymptoms()));
            record.setDiagnosis(request.getDiagnosis());
            record.setTests(StringListConverter.convertListToString(request.getTests()));
            record.setNotes(request.getNotes());
            record.setReferral(request.getReferral());
            record.setFollowUpDate(request.getFollowUpDate());
            record.setCreatedAt(LocalDateTime.now());

        } else {
            // 🔥 CREATE FLOW
            record = request.toEntity();

            Appointment appointment = new Appointment();
            appointment.setId(request.getAppointmentId());

            record.setAppointment(appointment);
        }

// 🔥 common save
        Long id = apRecordRepository.save(record).getId();

// prescription logic same rahega
        if(request.getPrescription() != null){
            request.getPrescription().setAppointmentId(request.getAppointmentId());
            prescriptionService.savePrescription(request.getPrescription());
        }

        return id;
    }


    @Override
    public void updateApRecord(ApRecordDTO request) throws HmsException {

        ApRecord existingRecord = apRecordRepository.findById(request.getId()).orElseThrow(()->
                new HmsException("Appointment Record doesn't exist"));

        existingRecord.setSymptoms(StringListConverter.convertListToString(request.getSymptoms()));
        existingRecord.setDiagnosis(request.getDiagnosis());
        existingRecord.setTests(StringListConverter.convertListToString(request.getTests()));
        existingRecord.setNotes(request.getNotes());
        existingRecord.setReferral(request.getReferral());
        existingRecord.setFollowUpDate(request.getFollowUpDate());
        existingRecord.setCreatedAt(request.getCreatedAt());

        apRecordRepository.save(existingRecord);
    }

    @Override
    public ApRecordDTO getApRecordByAppointmentId(Long appointmentId) throws HmsException {

        return apRecordRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(()-> new HmsException("Appointment doesnt exist with id")).toDto();

    }

    @Override
    public ApRecordDTO getApRecordDetailsByAppointmentId(Long appointmentId) throws HmsException {
        ApRecordDTO record = apRecordRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(()-> new HmsException("Appointment doesnt exist with id")).toDto();
        record.setPrescription( prescriptionService.getPrescriptionByAppointmentId(appointmentId));
        return record;

    }

    @Override
    public ApRecordDTO getApRecordById(Long recordId) throws HmsException {

        return apRecordRepository.findByAppointment_Id(recordId)
                .orElseThrow(()-> new HmsException("Appointment doesnt exist with id")).toDto();

    }

    @Override
    public List<RecordDetails> getApRecordByPatientId(Long patientId) throws HmsException {

        List<ApRecord> records = apRecordRepository. findByPatientId(patientId);
        List<RecordDetails> recordDetails = records.stream()
                .map(ApRecord::toRecordDetails)
                .toList();

        List<Long> doctorsIds = recordDetails.stream()
                .map(RecordDetails::getDoctorId)
                .distinct().toList();

        List<DoctorName> doctors = profileClient.getDoctorsById(doctorsIds);
        Map<Long, String> doctorMap = doctors.stream()
                .collect(Collectors.toMap(DoctorName::getId,
                        DoctorName::getName));

        recordDetails.forEach(record -> {
            String doctorName = doctorMap.get(record.getDoctorId());
            if(doctorName != null){
                record.setDoctorName(doctorName);
            } else {
                record.setDoctorName("Unknown Doctor");
            }
        });
        return recordDetails;
    }

    @Override
    public Boolean isRecordExists(Long appointmentId) throws HmsException {
        return apRecordRepository.existsByAppointment_Id(appointmentId);
    }


}
