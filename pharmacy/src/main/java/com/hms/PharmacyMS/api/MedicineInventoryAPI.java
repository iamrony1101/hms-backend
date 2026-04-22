package com.hms.PharmacyMS.api;

import com.hms.PharmacyMS.dto.MedicineInventoryDTO;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.service.MedicineInventoryService;
import com.hms.PharmacyMS.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/pharmacy/inventory")
public class MedicineInventoryAPI {

    @Autowired
    private MedicineInventoryService medicineInventoryService;

    @Autowired
    private MedicineService medicineService;

    @PostMapping("/add")
    public ResponseEntity<Long> createMedicineInventory(@RequestBody MedicineInventoryDTO medicineInventoryDTO) throws HmsException {
        medicineInventoryDTO.setAddedDate(LocalDate.now());
        medicineService.addStock(medicineInventoryDTO.getMedicineId(),medicineInventoryDTO.getQuantity());
        return new ResponseEntity<>(medicineInventoryService.addMedicine(medicineInventoryDTO), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<MedicineInventoryDTO> updateMedicineInventory(@RequestBody MedicineInventoryDTO medicineInventoryDTO) throws HmsException{

        return new ResponseEntity<>(medicineInventoryService.updateMedicine(medicineInventoryDTO),HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<MedicineInventoryDTO> getMedicineInventoryById(@PathVariable Long id) throws HmsException{
       return new ResponseEntity<>(medicineInventoryService.getMedicineInventoryById(id),HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<MedicineInventoryDTO>> getAllMedicineInventory(){
        return new ResponseEntity<>(medicineInventoryService.getAllMedicineInventory(), HttpStatus.OK);
    }





}
