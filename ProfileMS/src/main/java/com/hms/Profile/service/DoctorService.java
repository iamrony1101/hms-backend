package com.hms.Profile.service;

import com.hms.Profile.dto.DoctorDTO;
import com.hms.Profile.dto.DoctorDropdown;
import com.hms.Profile.dto.DoctorDropdownDTO;
import com.hms.Profile.entity.Doctor;
import com.hms.Profile.exception.HmsException;
import org.springframework.http.HttpHeaders;

import java.util.List;

public interface DoctorService {

    public Long addDoctor(DoctorDTO doctorDTO) throws HmsException;
    public DoctorDTO getDoctorById(Long id) throws HmsException;
    public Boolean doctorExist(Long id) throws HmsException;
    DoctorDTO updateDoctor(DoctorDTO doctorDTO)throws HmsException;
    public List<DoctorDTO> getAllDoctors() throws HmsException;
    public List<DoctorDropdown> getDoctorDropdowns() throws  HmsException;
    public List<DoctorDropdownDTO> getDoctorsById(List<Long> ids) throws HmsException;
}
