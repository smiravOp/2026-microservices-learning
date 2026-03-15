package com.Gaurav.address_microservice.service;

import com.Gaurav.address_microservice.dto.AddressDto;
import com.Gaurav.address_microservice.entity.Address;
import com.Gaurav.address_microservice.repsitory.AddressRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AddressServiceImpl implements AddressService{

    private AddressRepository addressRepository;

    @Override
    public AddressDto saveAddress(AddressDto addressDto) {
        Address address = mapToAddress(addressDto);
        Address fetchedAddress = addressRepository.save(address);
        return mapToAddressDto(fetchedAddress);
    }

    @Override
    public List<AddressDto> fetchAllAddress() {

       List<Address> addressList = addressRepository.findAll();
        return addressList.stream().map(this::mapToAddressDto).toList();
    }

    @Override
    public AddressDto fetchAddressById(Long id) {
        Address fetchedAddress = addressRepository.findById(id).get();
        return mapToAddressDto(fetchedAddress);
    }

    @Override
    public AddressDto updateAddress(AddressDto addressDto) {
        Address fetchedAddress = addressRepository.findById(addressDto.getId()).get();
        fetchedAddress.setCity(addressDto.getCity());
        fetchedAddress.setStreet(addressDto.getStreet());
        Address updatedAddress = addressRepository.save(fetchedAddress);
        return mapToAddressDto(updatedAddress);
    }

    @Override
    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }

    Address mapToAddress(AddressDto addressDto){
        Address address = new Address();
        address.setId(addressDto.getId());
        address.setCity(addressDto.getCity());
        address.setStreet(addressDto.getStreet());
        return address;
    }
    AddressDto mapToAddressDto(Address address){
        AddressDto addressDto = new AddressDto();
        addressDto.setId(address.getId());
        addressDto.setCity(address.getCity());
        addressDto.setStreet(address.getStreet());
        return addressDto;
    }
}
