package com.oops.abstrction;

public class Dog implements Animal {

	@Override
	public void sound() {
		System.out.println("Dog Sound like Bow Bow!!!");
	}

	@Override
	public void eat() {
		System.out.println("Dog can  Eat any thing!!! ");
	}

	@Override
	public void walk() {
		System.out.println("Dog can Walk and Run!!!");

	}

}
