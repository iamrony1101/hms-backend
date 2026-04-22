package com.hms.Profile.service;

import com.hms.Profile.dto.DoctorDropdown;
import com.hms.Profile.dto.DoctorDropdownDTO;
import com.hms.Profile.dto.PatientDTO;
import com.hms.Profile.entity.Patient;
import com.hms.Profile.exception.HmsException;
import org.springframework.http.HttpHeaders;

import java.util.List;

public interface PatientService {

    public Long addPatient(PatientDTO patientDTO) throws HmsException;
    public PatientDTO getPatientById(Long id) throws HmsException;
    public Boolean patientExist(Long id) throws HmsException;

    PatientDTO updatePatient(PatientDTO patientDTO) throws HmsException;
    public List<DoctorDropdown> getPatientsById(List<Long> ids) throws HmsException;
    public List<PatientDTO> getAllPatients() throws HmsException;

}
