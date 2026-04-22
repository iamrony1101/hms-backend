package com.hms.Profile.entity;

import com.hms.Profile.dto.BloodGroup;
import com.hms.Profile.dto.DoctorDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String email;
    private LocalDate dob;
    private Long profilePictureId;
    private String phone;
    private String address;
    @Column(unique = true)
    private String licenseNo;
    private String specialization;
    private String department;
    private Integer totalExp;

    public DoctorDTO toDTO(){
        return new DoctorDTO(this.id,this.name,this.email,this.dob, this.profilePictureId ,this.phone,this.address,this.licenseNo,this.specialization,this.department,this.totalExp);
    }

}
