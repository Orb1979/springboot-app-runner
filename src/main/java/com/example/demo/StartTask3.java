package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class StartTask3  implements StartTask{

	@Override
	public void execute() {
		System.out.println("StartTask3 executed");
	}
}
