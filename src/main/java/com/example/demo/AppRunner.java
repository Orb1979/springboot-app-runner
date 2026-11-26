package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AppRunner implements CommandLineRunner {
  private final List<StartTask> tasks;

	public AppRunner(List<StartTask> tasks) {
		System.out.println("AppRunner is created with " + tasks.size() + " tasks");
		this.tasks = tasks;
	}

	@Override
	public void run(String... args) throws Exception {
		tasks.forEach(StartTask::execute);
	}
}
