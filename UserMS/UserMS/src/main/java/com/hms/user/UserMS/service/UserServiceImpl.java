package com.hms.user.UserMS.service;

import com.hms.user.UserMS.clients.Profile;
import com.hms.user.UserMS.clients.UserProfile;
import com.hms.user.UserMS.dto.MonthlyRoleCountDTO;
import com.hms.user.UserMS.dto.RegistrationCountsDTO;
import com.hms.user.UserMS.dto.Roles;
import com.hms.user.UserMS.dto.UserDTO;
import com.hms.user.UserMS.entity.User;
import com.hms.user.UserMS.exception.HmsException;
import com.hms.user.UserMS.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.annotation.JsonAppend;

import java.util.List;
import java.util.Optional;

@Service("userService")
@Transactional
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ApiService apiService;

    @Autowired
    private UserProfile userProfile;

    @Override
    public void registerUser(UserDTO userDTO) throws HmsException {
        Optional<User> ExistingUser = userRepository.findByEmail(userDTO.getEmail());
        if(ExistingUser.isPresent()) {
            throw new HmsException("USER_ALREADY_EXISTS");
        }
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        Long profileId= null;
        if(userDTO.getRole().equals(Roles.DOCTOR)){
                profileId = userProfile.addDoctor(userDTO);
        } else if (userDTO.getRole().equals(Roles.PATIENT)) {
                profileId = userProfile.addPatient(userDTO);
        }
        userDTO.setProfileId(profileId);
        userRepository.save(userDTO.toEntity());
    }

    @Override
    public UserDTO loginUser(UserDTO userDTO) throws HmsException {
        User user = userRepository.findByEmail(userDTO.getEmail()).orElseThrow(()->
                new HmsException("USER_NOT_FOUND"));
        if(!passwordEncoder.matches(userDTO.getPassword(), user.getPassword())){
            throw new HmsException("INVALID_CREDENTIALS");
        }
        user.setPassword(null);
        return user.toDto();
    }

    @Override
    public UserDTO getUserById(Long id) throws HmsException{
        return userRepository.findById(id).orElseThrow(()->
                new HmsException("user not find by id " + id)).toDto();

    }

    @Override
    public void updateUser(UserDTO userDTO) {

    }

    @Override
    public UserDTO getUser(String email) throws HmsException {
        return userRepository.findByEmail(email).orElseThrow(()-> new
                HmsException("USER_NOT_FOUND")).toDto();
    }

    @Override
    public Long getProfile(Long id) throws HmsException {
        User user = userRepository.findById(id).orElseThrow(() -> new HmsException("USER_NOT_FOUND"));
        if (user.getRole().equals(Roles.DOCTOR)) {
            return userProfile.getDoctor(id);
        } else if(user.getRole().equals(Roles.PATIENT)){
            return userProfile.getPatient(id);
        }

        throw new HmsException("INVALID_USER_ROLE");
    }

    @Override
    public RegistrationCountsDTO getMonthlyRegistrationCounts() {

        List<MonthlyRoleCountDTO> doctorCounts = userRepository.countRegistrationsByRoleGroupedByMonth(Roles.DOCTOR);
        List<MonthlyRoleCountDTO> patientCounts = userRepository.countRegistrationsByRoleGroupedByMonth(Roles.PATIENT);

        return new RegistrationCountsDTO(doctorCounts,patientCounts);
    }
}
