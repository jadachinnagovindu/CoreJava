package com.test;

public class Garbage01 {
	
	protected void finalize() {
		System.out.println("garbage collected");
	}


	public static void main(String[] args) {
		
		Garbage01 b=new Garbage01();
		Garbage01 b1=new Garbage01();
		Garbage01 b2=new Garbage01();
		System.out.println(b);
		System.out.println(b1);
		System.out.println(b2);
//		b1=null;
////		System.gc();
//		b1=b2;
//		System.out.println(b1);
//		System.out.println(b2);
		System.out.println(b1);
		b=b1;
		b1=null;
		b=null;
		System.out.println(b1);
		System.out.println(b);
		System.gc();
		new Garbage01();
		System.out.println();
		System.out.println();
		
		
		
		
		

	}

}