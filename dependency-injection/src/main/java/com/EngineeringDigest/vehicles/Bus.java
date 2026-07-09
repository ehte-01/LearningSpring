package com.EngineeringDigest.vehicles;

public class Bus implements Vehicle {
	
	private DiscountService discountService;
	
public Bus() {
		
	}

	public Bus(DiscountService discountService) {
		this.discountService=discountService;
	}
	
	
	public void setDiscountService(DiscountService discountService) {
		this.discountService = discountService;
	}


	public String getMileage() {
		return "20 kmpl";
	}

	@Override
	public String getDiscountMessage() {
	return this.discountService.getDiscountMessage();
	}

}
