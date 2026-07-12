package com.engineeringDigest.vehicles;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("myCar")
@Scope("prototype")
public class Car implements Vehicle {
	
	@Autowired
	@Qualifier("WWEDiscountServiceImpl")
	private DiscountService discountService;
	
	@Value("${car.mrp}")
	private double mrp;
	
	
	public double getMrp() {
		return mrp;
	}

	@Override
	public String getMileage() {
		return "20 kmpl";
	}
	
	public String getDiscountMessage() {
		return this.discountService.getDiscountMessage();
	}

	
//	@Autowired
//	@Qualifier("festivalDiscountServiceImpl")
//	public void setDiscountService(DiscountService discountService) {
//		this.discountService=discountService;
//	}
//	
//	@Autowired
//	public Car(@Qualifier("festivalDiscountServiceImpl")DiscountService discountService) {
//		this.discountService=discountService;
//	}
}
 