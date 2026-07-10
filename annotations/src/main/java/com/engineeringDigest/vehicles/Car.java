package com.engineeringDigest.vehicles;

import org.springframework.stereotype.Component;

@Component("myCar")
public class Car implements Vehicle {
	
	@Override
	public String getMileage() {
		return "20 kmpl";
	}
}
