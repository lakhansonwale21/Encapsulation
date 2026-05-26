package com.person;

public class Person {
	
	private int age;
	private String name;
	
	void setAge(int age) {
		if(age < 110) {
			
			this.age =age;
			
		}
		else {
			System.out.println("Invalid age");
		}
		
	}
	
	void setName(String name) {
		if(name != null) {
			
			this.name =name;
			
		}
		else {
			System.out.println("Invalid name");
		}
		
	}
	
	void display() {
		System.out.println("Name = " + name);
		System.out.println("Age = " + age);
	}

}
