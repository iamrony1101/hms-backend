package com.hms.appointment.service;

import com.hms.appointment.dto.MedicineDTO;
import com.hms.appointment.entity.Medicine;
import com.hms.appointment.repository.MedicineRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MedicineServiceImpl implements MedicineService{

    @Autowired
    private MedicineRepository medicineRepository;

    @Override
    public Long saveMedicine(MedicineDTO request) {
        return medicineRepository.save(request.toEntity()).getId();
    }

    @Override
    public List<MedicineDTO> saveAllMedicines(List<MedicineDTO> requestList) {

        return ((List<Medicine>) medicineRepository.saveAll(
                requestList.stream().map(MedicineDTO::toEntity).toList())).stream()
                .map(Medicine::toDto).toList();
    }

    @Override
    public List<MedicineDTO> getAllMedicinesByPrescriptionId(Long prescriptionId) {

        return ((List<Medicine>) medicineRepository.findByPrescription_Id(prescriptionId)).stream()
                .map(Medicine::toDto).toList();
    }

    @Override
    public List<MedicineDTO> getMedicinesByPrescriptionIds(List<Long> prescriptionIds) {
        return medicineRepository.findAllByPrescription_IdIn(prescriptionIds).stream().map(Medicine::toDto).toList();
    }
}

















