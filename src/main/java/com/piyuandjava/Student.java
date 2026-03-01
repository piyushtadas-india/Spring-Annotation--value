package com.piyuandjava;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	@Value("1")
	private int id;

	@Value("Ram")
	private String name;

	@Value("Pune")
	private String address;

	@Value("25")
	private int age;

	// array
	@Value("#{'java,spring,hibernate'.split(',') }")
	private String[] sub;

	@Value("#{'reading, writing, speaking' }")
	private List<String> skills;

	public void getStudent() {
		System.out.println("Student Details: ");
		System.out.println("ID: " + id);
		System.out.println("Name : " + name);
		System.out.println("Age: " + age);
		System.out.println("Address: " + address);

		for (String str : sub) {
			System.out.println("subject: " + str);

		}

		for (String sk : skills) {
			System.out.println("skills: " + sk);
		}

	}
}
