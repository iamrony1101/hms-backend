package com.hms.PharmacyMS.api;

import com.hms.PharmacyMS.dto.MedicineDTO;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/pharmacy/medicines")
public class MedicineAPI {

    @Autowired
    private MedicineService medicineService;

    @PostMapping("/add")
    public ResponseEntity<Long> createMedicine(@RequestBody MedicineDTO medicineDTO) throws HmsException {
        Long id = medicineService.addMedicine(medicineDTO);
        return new ResponseEntity<>(id, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<MedicineDTO> getMedicineById(@PathVariable Long id)throws HmsException{
        return new ResponseEntity<>(medicineService.findById(id),HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateMedicine(@RequestBody MedicineDTO medicineDTO)throws HmsException{
        medicineService.updateMedicine(medicineDTO);
        return new ResponseEntity<>("Medicine update succesfully",HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<MedicineDTO>> getAllMedicines()throws HmsException{
        return new ResponseEntity<>(medicineService.getAllMedicine(), HttpStatus.OK);
    }


}
