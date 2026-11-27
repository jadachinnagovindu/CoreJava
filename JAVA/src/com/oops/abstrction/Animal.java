package com.oops.abstrction;

public interface Animal {
	public static final String ORG_NAME="VCUBE";
	public abstract void sound();
	public abstract void eat();
	public abstract void walk();
	default void sleep() {
		System.out.println("mostly animals are sleep night time ");
	}
	
	

}
