package com.engineeringDigest.vehicles;

import org.springframework.stereotype.Component;

@Component
public class WWEDiscountServiceImpl implements DiscountService {

	@Override
	public String getDiscountMessage() {
		return "1% discount";
	}

}
