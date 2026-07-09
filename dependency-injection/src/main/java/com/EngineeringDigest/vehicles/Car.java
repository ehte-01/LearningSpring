package com.EngineeringDigest.vehicles;

public class Car implements Vehicle {
		
	private DiscountService discountService;
	
	public Car() {
		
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
