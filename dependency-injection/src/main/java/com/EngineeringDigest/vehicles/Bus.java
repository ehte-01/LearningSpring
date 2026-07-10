package com.EngineeringDigest.vehicles;

public class Bus implements Vehicle {
	
	private DiscountService discountService;
	private String brandName;
	private double mrp;
	
public Bus() {
		
	}
	
	public double getMrp() {
	return mrp;
}

public void setMrp(double mrp) {
	this.mrp = mrp;
}

	public String getBrandName() {
	return brandName;
}

	public void setBrandName(String brandName) {
	this.brandName = brandName;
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
