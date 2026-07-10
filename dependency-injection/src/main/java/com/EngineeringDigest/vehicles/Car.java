package com.EngineeringDigest.vehicles;

public class Car implements Vehicle {
		
	private DiscountService discountService;
	private String brandName;
	private double mrp;
	
	public Car() {
		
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


	public Car(DiscountService discountService) {
		this.discountService=discountService;
	}
	
	public void setDiscountService(DiscountService discountService) {
		this.discountService = discountService;
	}
	
		public String getMileage() {
			return "30 kmpl";
			}

		@Override
		public String getDiscountMessage() {
			return this.discountService.getDiscountMessage();
		}
}
