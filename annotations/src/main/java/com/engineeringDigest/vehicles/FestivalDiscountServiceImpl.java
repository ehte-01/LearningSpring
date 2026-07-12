package com.engineeringDigest.vehicles;

import org.springframework.stereotype.Component;

@Component
public class FestivalDiscountServiceImpl implements DiscountService {
	
	@Override
	public String getDiscountMessage() {
		return "Please contact our customer care team";
	}
}
