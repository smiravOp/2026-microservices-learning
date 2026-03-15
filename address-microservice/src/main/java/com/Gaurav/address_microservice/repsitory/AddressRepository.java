package com.Gaurav.address_microservice.repsitory;

import com.Gaurav.address_microservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
