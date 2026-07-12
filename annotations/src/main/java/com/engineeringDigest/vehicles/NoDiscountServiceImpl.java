package com.engineeringDigest.vehicles;

public class NoDiscountServiceImpl implements DiscountService {

	@Override
	public String getDiscountMessage() {
		return "No Discount";
	}

}
