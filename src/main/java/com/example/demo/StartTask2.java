package com.example.demo;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1010)
public class StartTask2 implements StartTask{

	public StartTask2() {
		System.out.println("StartTask2 created");
	}

	@Override
	public void execute() {
		System.out.println("startTask2 executed");
	}
}
