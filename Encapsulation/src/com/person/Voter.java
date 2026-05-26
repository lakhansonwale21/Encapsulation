package com.person;

public class Voter {
	private int age;
	private String name;
	
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age >= 18 && age <= 110) {
		    this.age = age;
		}
		else {
			System.out.println("Enter a valid age");
		}
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if(name != null) {
		this.name = name;
		}
		else {
			System.out.println("Enter a name");
		}
	}
	@Override
	public String toString() {
		return "Voter [age=" + age + ", name=" + name + "]";
	}
	
	
	
	

}
