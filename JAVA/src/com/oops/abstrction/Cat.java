package com.oops.abstrction;

public class Cat implements Animal {
	
//	Default methods are allowed only in interfaces
	@Override
	public  void sleep()
	{
		System.out.println("Cat sleep day and night beause of cat is very Lazy");
	}
	
	@Override
	public void sound()
	{
		System.out.println("Cat Animal Sound Like Meow meow");
	}
	@Override
	public void eat()
	{
		System.out.println("Cat eats the rats");
	}
	@Override
	public void walk()
	{
		System.out.println("Cat walks Cat-walk");
	}
}
