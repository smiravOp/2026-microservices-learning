package com.Gaurav.address_microservice.controller;

import com.Gaurav.address_microservice.dto.AddressDto;
import com.Gaurav.address_microservice.service.AddressService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/base/address")
public class AddressController {

    private AddressService addressService;

    @PostMapping("/saveAddress")
    public ResponseEntity<AddressDto> saveAddress(@RequestBody  AddressDto addressDto) {
        return new ResponseEntity<>(addressService.saveAddress(addressDto), HttpStatus.CREATED);
    }

    @GetMapping("/findAllAddresses")
    public ResponseEntity<List<AddressDto>> findAllAddresses(){
        return new ResponseEntity<>(addressService.fetchAllAddress(),HttpStatus.OK);
    }

    @GetMapping("/findAddressById/{id}")
    public ResponseEntity<AddressDto> findAddressById(@PathVariable Long id){
        return new ResponseEntity<>(addressService.fetchAddressById(id),HttpStatus.OK);
    }

    @PutMapping("/updateAddress/{id}")
    public ResponseEntity<AddressDto> updateAddress(@RequestBody AddressDto addressDto,@PathVariable Long id){
        addressDto.setId(id);
        return new ResponseEntity<>(addressService.updateAddress(addressDto),HttpStatus.OK);
    }

    @DeleteMapping("/deleteMapping/{id}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long id){
        addressService.deleteAddress(id);
        return new ResponseEntity<>("Address deleted successfully",HttpStatus.OK);
    }
}