package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements ElecDevice {
	public void useDevice() {
		System.out.println("laptop is using");
	}
}
