package com.engineeringDigest.vehicles;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpring {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
		context.getBean("myCar",Vehicle.class);
		Vehicle bean= context.getBean("myCar",Vehicle.class);
		System.out.println(bean.getMileage());
	}
}
