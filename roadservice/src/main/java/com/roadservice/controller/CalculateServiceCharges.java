
package com.roadservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CalculateServiceCharges {

	@GetMapping("/service/{serviceType}")
	public int serviceCharge(@PathVariable String serviceType) {
		int charge;
		if ("towing".equalsIgnoreCase(serviceType)) {
			charge = 1000;
		} else if ("mechanic".equalsIgnoreCase(serviceType)) {
			charge = 500;
		} else {
			charge = 200;
		}
		return charge;
	}

}
