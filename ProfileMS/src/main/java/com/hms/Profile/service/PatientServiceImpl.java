package com.hms.Profile.service;

import com.hms.Profile.dto.DoctorDropdown;
import com.hms.Profile.dto.DoctorDropdownDTO;
import com.hms.Profile.dto.PatientDTO;
import com.hms.Profile.entity.Patient;
import com.hms.Profile.exception.HmsException;
import com.hms.Profile.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService{

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Long addPatient(PatientDTO patientDTO) throws HmsException {
        if(patientDTO.getEmail() !=null && patientRepository.findByEmail(patientDTO.getEmail()).isPresent()) throw new
                HmsException("PATIENT_ALREADY_EXISTS");
        if( patientDTO.getAadharNo() !=null && patientRepository.findByAadharNo(patientDTO.getAadharNo()).isPresent()) throw new
                HmsException("PATIENT_ALREADY_EXISTS");
      return   patientRepository.save(patientDTO.toEntity()).getId();
    }

    @Override
    public PatientDTO getPatientById(Long id) throws HmsException {
        return patientRepository.findById(id).orElseThrow(()->new
                HmsException("PATIENT_NOT_FOUND")).toDTO();
    }

    @Override
    public Boolean patientExist(Long id) throws HmsException {
        return patientRepository.existsById(id);
    }


    @Override
    public PatientDTO updatePatient(PatientDTO patientDTO) throws HmsException {

        if(patientDTO.getId() == null){
            throw new HmsException("PATIENT_ID_REQUIRED");
        }


        Patient patient= patientRepository.findById(patientDTO.getId()).orElseThrow(()->new
                HmsException("PATIENT_NOT_FOUND"));


        patient.setDob(patientDTO.getDob());
        patient.setPhone(patientDTO.getPhone());
        patient.setAddress(patientDTO.getAddress());
        patient.setAadharNo(patientDTO.getAadharNo());
        patient.setBloodGroup(patientDTO.getBloodGroup());
        patient.setAllergies(patientDTO.getAllergies());
        patient.setChronicDisease(patientDTO.getChronicDisease());
        return patientRepository.save(patient).toDTO();
    }

    @Override
    public List<DoctorDropdown> getPatientsById(List<Long> ids) throws HmsException {
        return patientRepository.findAllPatientDropdownsByIds(ids);
    }

    @Override
    public List<PatientDTO> getAllPatients() throws HmsException {
        return ((List<Patient>) patientRepository.findAll()).stream().map(patient ->
                patient.toDTO()).toList();
    }
}
