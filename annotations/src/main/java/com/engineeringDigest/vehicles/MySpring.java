package com.engineeringDigest.vehicles;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpring {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("config.xml");
		Car bean=context.getBean("myCar",Car.class);
		Car bean2=context.getBean("myCar",Car.class);
		System.out.println(bean==bean2);
		
//		Vehicle bean= context.getBean("myCar",Vehicle.class);
//		System.out.println(bean.getMileage());
//		System.out.println(bean.getDiscountMessage());
//		System.out.println(bean.getMrp());
	}
}
