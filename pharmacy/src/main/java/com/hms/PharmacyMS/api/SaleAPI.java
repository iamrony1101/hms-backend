package com.hms.PharmacyMS.api;

import com.hms.PharmacyMS.dto.SaleDTO;
import com.hms.PharmacyMS.dto.SaleItemDTO;
import com.hms.PharmacyMS.dto.SaleRequest;
import com.hms.PharmacyMS.exception.HmsException;
import com.hms.PharmacyMS.service.SaleItemService;
import com.hms.PharmacyMS.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("/pharmacy/sales")
public class SaleAPI {

    private final SaleService saleService;
    private final SaleItemService saleItemService;

    @PostMapping("/create")
    public ResponseEntity<Long> createSale(@RequestBody SaleRequest dto) throws HmsException{
        return new ResponseEntity<>(saleService.createSale(dto), HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateSale(@RequestBody SaleDTO dto) throws HmsException {
        saleService.updateSale(dto);
        return new ResponseEntity<>("Sale updated succesfully", HttpStatus.OK);
    }

    @GetMapping("/getSaleItems/{saleId}")
    public ResponseEntity<List<SaleItemDTO>> getSaleItems(@PathVariable Long saleId) throws HmsException {
        List<SaleItemDTO> saleItems = saleItemService.getSaleItemsBySaleId(saleId);
        return new ResponseEntity<>(saleItems,HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<SaleDTO> getSale(@PathVariable Long id) throws HmsException{
        SaleDTO sale = saleService.getSaleById(id);
        return new ResponseEntity<>(sale,HttpStatus.OK);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<SaleDTO>> getAllSales() throws HmsException{
        List<SaleDTO> sales = saleService.getAllSales();
        return new ResponseEntity<>(sales,HttpStatus.OK);
    }


}

























