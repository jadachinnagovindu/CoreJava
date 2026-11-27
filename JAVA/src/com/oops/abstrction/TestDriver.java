package com.oops.abstrction;

public class TestDriver {

	public static void main(String[] args) {
		System.out.println("Animal Spark is ");
		System.out.println("CAt Info**********************");
		 Animal c=new Cat();
		 c.sound();
		 c.walk();
		 c.eat();
		 c.sleep();
		 System.out.println("Dog Info**********************");
		 Animal d=new Dog();
		 d.sound();
		 d.walk();
		 d.eat();
		 d.sleep();
		 

	}

}
