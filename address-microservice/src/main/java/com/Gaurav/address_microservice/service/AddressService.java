package com.Gaurav.address_microservice.service;

import com.Gaurav.address_microservice.dto.AddressDto;

import java.util.List;

public interface AddressService {

    AddressDto saveAddress(AddressDto addressDto);

    List<AddressDto> fetchAllAddress();

    AddressDto fetchAddressById(Long id);

    AddressDto updateAddress(AddressDto addressDto);

    void deleteAddress(Long id);
}
