package com.example.demo;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class StartTask1 implements StartTask{

	public StartTask1() {
		System.out.println("StartTask1 created");
	}

	@Override
	public void execute() {
		System.out.println("StartTask1 executed");
	}
}
