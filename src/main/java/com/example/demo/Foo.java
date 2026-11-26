package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Foo {

	public Foo() {
		System.out.println("im a component Foo, I get auto created by Spring");
	}

}
