package com.hms.appointment.entity;

import com.hms.appointment.dto.ApRecordDTO;
import com.hms.appointment.dto.AppointmentDTO;
import com.hms.appointment.dto.RecordDetails;
import com.hms.appointment.utility.StringListConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class ApRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    private Long doctorId;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="appointment_id")
    private Appointment appointment;
    private String symptoms;
    private String diagnosis;
    private String tests;
    private String notes;
    private String referral;
    private LocalDate followUpDate;
    private LocalDateTime createdAt;

    public ApRecordDTO toDto(){
        return new ApRecordDTO(this.id,this.patientId,this.doctorId,appointment.getId(),
                StringListConverter.convertStringToList(symptoms), diagnosis,
                StringListConverter.convertStringToList(tests),
                this.notes, this.referral, null, this.followUpDate, this.createdAt);
    }

    public RecordDetails toRecordDetails(){
        return new RecordDetails(this.id,this.patientId,this.doctorId,null,appointment.getId(),
                StringListConverter.convertStringToList(symptoms), diagnosis,
                StringListConverter.convertStringToList(tests),
                this.notes, this.referral,this.followUpDate, this.createdAt);
    }



}
