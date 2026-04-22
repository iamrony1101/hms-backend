package com.hms.Profile.entity;


import com.hms.Profile.dto.BloodGroup;
import com.hms.Profile.dto.PatientDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Patient {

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
    private String aadharNo;
    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;
    private String allergies;
    private String chronicDisease;




    public PatientDTO toDTO(){
        return new PatientDTO(this.id,this.name,this.email,this.dob,this.profilePictureId,this.phone,this.address,this.aadharNo,this.bloodGroup,
                this.allergies,this.chronicDisease);
    }

}
