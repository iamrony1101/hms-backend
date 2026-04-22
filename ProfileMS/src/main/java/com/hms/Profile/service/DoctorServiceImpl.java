package com.hms.Profile.service;

import com.hms.Profile.dto.DoctorDTO;
import com.hms.Profile.dto.DoctorDropdown;
import com.hms.Profile.dto.DoctorDropdownDTO;
import com.hms.Profile.entity.Doctor;
import com.hms.Profile.exception.HmsException;
import com.hms.Profile.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService{

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Long addDoctor(DoctorDTO doctorDTO) throws HmsException {
        if( doctorDTO.getEmail() !=null && doctorRepository.findByEmail(doctorDTO.getEmail()).isPresent())throw new
                HmsException("DOCTOR_ALREADY_EXISTS");

        if( doctorDTO.getLicenseNo() !=null && doctorRepository.findByLicenseNo(doctorDTO.getLicenseNo()).isPresent())throw new
                HmsException("DOCTOR_ALREADY_EXISTS");

       return doctorRepository.save(doctorDTO.toEntity()).getId();
    }

    @Override
    public DoctorDTO getDoctorById(Long id) throws HmsException {
        return doctorRepository.findById(id).orElseThrow(()->new HmsException("DOCTOR_NOT_FOUND")).toDTO();
    }


    @Override
    public DoctorDTO updateDoctor(DoctorDTO doctorDTO) throws HmsException {

        if(doctorDTO.getId() == null){
            throw new HmsException("DOCTOR_NOT_FOUND");
        }

        Doctor doctor = doctorRepository.findById(doctorDTO.getId())
                .orElseThrow(()-> new HmsException("DOCTOR_NOT_FOUND"));

        doctor.setDob(doctorDTO.getDob());
        doctor.setPhone(doctorDTO.getPhone());
        doctor.setAddress(doctorDTO.getAddress());
        doctor.setLicenseNo(doctorDTO.getLicenseNo());
        doctor.setSpecialization(doctorDTO.getSpecialization());
        doctor.setDepartment(doctorDTO.getDepartment());
        doctor.setTotalExp(doctorDTO.getTotalExp());

        return doctorRepository.save(doctor).toDTO();
    }

    @Override
    public List<DoctorDTO> getAllDoctors() throws HmsException {
        return ((List<Doctor>) doctorRepository.findAll()).stream().map(doctor ->
                doctor.toDTO()).toList();
    }

    @Override
    public List<DoctorDropdown> getDoctorDropdowns() throws HmsException {
        return doctorRepository.findAllDoctorsDropdowns();
    }

    @Override
    public List<DoctorDropdownDTO> getDoctorsById(List<Long> ids) throws HmsException {
        List<Doctor> doctors = doctorRepository.findAllById(ids);

        return doctors.stream().map(d->
                new DoctorDropdownDTO(d.getId(),
                        d.getName())).toList();
    }

    @Override
    public Boolean doctorExist(Long id) throws HmsException {
        return doctorRepository.existsById(id);
    }
}
