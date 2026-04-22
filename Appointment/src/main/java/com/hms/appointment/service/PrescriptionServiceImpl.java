package com.hms.appointment.service;

import com.hms.appointment.clients.ProfileClient;
import com.hms.appointment.dto.DoctorName;
import com.hms.appointment.dto.MedicineDTO;
import com.hms.appointment.dto.PrescriptionDTO;
import com.hms.appointment.dto.PrescriptionDetails;
import com.hms.appointment.entity.Prescription;
import com.hms.appointment.exception.HmsException;
import com.hms.appointment.repository.PrescriptionRepository;
import com.netflix.discovery.converters.Auto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService{

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    private final ProfileClient profileClient;

    @Autowired
    private MedicineService medicineService;

    @Override
    public Long savePrescription(PrescriptionDTO request) {
        request.setPrescriptionDate(LocalDate.now());
        Long prescriptionId = prescriptionRepository.save(request.toEntity()).getId();
        request.getMedicines().forEach(medicine -> {
            medicine.setPrescriptionId(prescriptionId);
        });
        request.setMedicines(medicineService.saveAllMedicines(request.getMedicines()));
        return prescriptionId;
    }

    @Override
    public PrescriptionDTO getPrescriptionByAppointmentId(Long appointmentId) throws HmsException {
        PrescriptionDTO prescriptionDTO = prescriptionRepository.findByAppointment_Id(appointmentId)
                .orElseThrow(()-> new HmsException("Prescription not found with id:- "+appointmentId)).toDTO();

        prescriptionDTO.setMedicines(medicineService.getAllMedicinesByPrescriptionId(prescriptionDTO.getId()));
        return prescriptionDTO;
    }

    @Override
    public PrescriptionDTO getPrescriptionById(Long prescriptionId) throws HmsException {

        PrescriptionDTO dto = prescriptionRepository.findById(prescriptionId).orElseThrow(()-> new HmsException("PRESCRIPTION_NOT_FOUND")).toDTO();

        dto.setMedicines(medicineService.getAllMedicinesByPrescriptionId(dto.getId()));

        return dto;
    }

    @Override
    public List<PrescriptionDetails> getPrescriptionsByPatientId(Long patientId) throws HmsException {

        List<Prescription> prescriptions = prescriptionRepository.findAllByPatientId(patientId);
        List<PrescriptionDetails> prescriptionDetails = prescriptions.stream()
                .map(Prescription::toDetails).toList();
        prescriptionDetails.forEach(details-> {
            details.setMedicines(medicineService.getAllMedicinesByPrescriptionId(details.getId()));
        });

        List<Long> doctorIds = prescriptionDetails.stream().map(PrescriptionDetails::getDoctorId)
                .distinct().toList();

        List<DoctorName> doctorNames = profileClient.getDoctorsById(doctorIds);

        Map<Long, String> doctorMap = doctorNames.stream()
                .collect(Collectors.toMap(DoctorName::getId,
                        DoctorName::getName));
        prescriptionDetails.forEach(details-> {
            String doctorName = doctorMap.get(details.getDoctorId());
            if(doctorName !=null){
                details.setDoctorName(doctorName);
            } else {
                details.setDoctorName("Unknown Doctor");
            }
        });
        return prescriptionDetails;
    }

    @Override
    public List<PrescriptionDetails> getPrescriptions() throws HmsException {
      List<Prescription> prescriptions = (List<Prescription>)
              prescriptionRepository.findAll();

      List<PrescriptionDetails> prescriptionDetails = prescriptions.stream()
              .map(Prescription::toDetails)
              .toList();

      List<Long> doctorIds = prescriptionDetails.stream()
              .map(PrescriptionDetails::getDoctorId)
              .distinct()
              .toList();

      List<Long> patientIds = prescriptionDetails.stream()
                .map(PrescriptionDetails::getPatientId)
                .distinct()
                .toList();

      List<DoctorName> doctorNames = profileClient.getDoctorsById(doctorIds);
      List<DoctorName> patientNames = profileClient.getPatientsById(patientIds);

      Map<Long, String> doctorMap = doctorNames.stream()
              .collect(Collectors.toMap(DoctorName::getId, DoctorName::getName));

        Map<Long, String> patientMap = patientNames.stream()
                .collect(Collectors.toMap(DoctorName::getId, DoctorName::getName));

        prescriptionDetails.forEach(details-> {
            String doctorName = doctorMap.get(details.getDoctorId());
            String patientName = patientMap.get(details.getPatientId());

            if(doctorName !=null){
                details.setDoctorName(doctorName);
            } else {
                details.setDoctorName("Unknown Doctor");
            }

            if(patientName !=null){
                details.setPatientName(patientName);
            } else {
                details.setPatientName("Unknown Doctor");
            }
        });

        return prescriptionDetails;
    }

    @Override
    public List<MedicineDTO> getMedicineByPatientId(Long patientId)  {

        List<Long> pIds = prescriptionRepository.findAllPreIdsByPatient(patientId);
        return medicineService.getMedicinesByPrescriptionIds(pIds);
    }
}



























