package com.EngineeringDigest.vehicles;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpringApp {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		Vehicle vehicle1 = context.getBean("myVehicle",Vehicle.class);
		Vehicle vehicle2 = context.getBean("myVehicle",Vehicle.class);
		System.out.println(vehicle1==vehicle2);
		
//		System.out.println(vehicle.getMileage());
//		System.out.println(vehicle.getDiscountMessage());
//		System.out.println(vehicle.getBrandName());
//		System.out.println(vehicle.getMrp());
	}

}
  