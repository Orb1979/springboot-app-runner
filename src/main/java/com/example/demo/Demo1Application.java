package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@SpringBootApplication
public class Demo1Application {

	public static void main(String[] args) {
		System.out.println("Main is called");
		SpringApplication.run(Demo1Application.class, args);
		System.out.println("Spring context is loaded");
	}

	// create a (inner) class that implements CommandLineRunner and is annotated with @Component
	// Components get auto created and all runners gets executed automatically after the spring context is loaded
	@Component
	public class MyComponent implements CommandLineRunner {
		@Override
		public void run(String... args) throws Exception {
			System.out.println("MyComponent run is auto executed");
		}
	}

	// create an anonymous class that implements CommandLineRunner,
	// A @Bean method gets picked up because it sits inside a @Configuration class.
	// (e.g. @SpringBootApplication, @Configuration, @Component, @Service,  @Controller)
	@Bean
	public CommandLineRunner myRunner1() {
		return new CommandLineRunner() {
			@Override
			public void run(String... args) throws Exception {
				System.out.println("command line runner 1");
			}
		};
	}



	// same as above, but as a lambda, because commandLine runner has only 1 method
	@Bean
	public CommandLineRunner myRunner2() {
		return args -> System.out.println("command line runner 2");
	}

/*
@Component on a class means:
	- Spring, on startup, will create an instance of that class,
	- give it whatever parameters it needs (from the container),
	- and register that instance inside its container (an internal registry/map of objects it manages),
	so it can hand that instance out later whenever something needs it.

Without @Component, none of that happens — the class just sits there, unused.

Bean on a method means:
	- Spring, calls this method on startup,
 	- give it whatever parameters it needs,
 	- and register whatever it returns (CommandLineRunner in this case)
		"Register" means Spring stores the returned object inside its container (an internal registry/map of objects it manages),
		so it can hand that object out later whenever something needs it.
	  container["myRunner"] = <the lambda object>
	  Inject it into other classes' constructors/fields if something asks for a CommandLineRunner

Without @Bean, none of that happens — the method just sits there, unused.
- @Component: You annotate the class, and component scanning finds it and instantiates it.
- @Bean: You annotate a factory method, and you create the object yourself in the method body.
  This lets you configure it by hand, choose the implementation, or register classes you can't annotate,
  such as third-party ones.
*/

}
