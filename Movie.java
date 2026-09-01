package com.test;

public class Movie {
	
	
	static String threatreName="Arjun";
	static String threatreLocation="Kphp";
	String movieName;
	String movieBudget;
	String ReleaseDate;
	public static void main(String[] args) {
		
		Movie m=new Movie();
		m.movieName="irumudu";
		m.movieBudget="50cr";
		m.ReleaseDate="22-08-2026";
		System.out.println();
		System.out.println("treatre name "+threatreName);
		System.out.println("treatreLocation "+threatreLocation);
		System.out.println("movieName "+m.movieName);
		System.out.println("movieBudget "+m.movieBudget);
		System.out.println("ReleaseDate - "+m.ReleaseDate);
		System.out.println();
		Movie m1=new Movie();
		m1.movieName="taxic";
		m1.movieBudget="200cr";
		m1.ReleaseDate="26-08-2026";
		System.out.println();
		System.out.println("treatre name "+threatreName);
		System.out.println("treatreLocation "+threatreLocation);
		System.out.println("movieName "+m1.movieName);
		System.out.println("movieBudget "+m1.movieBudget);
		System.out.println("ReleaseDate - "+m1.ReleaseDate);
		System.out.println();
		Movie m2=new Movie();
		m2.movieName="Hussaru Pittalu";
		m2.movieBudget="50lakhs";
		m2.ReleaseDate="19-08-2026";
		System.out.println();
		System.out.println("treatre name "+threatreName);
		System.out.println("treatreLocation "+threatreLocation);
		System.out.println("movieName "+m2.movieName);
		System.out.println("movieBudget "+m2.movieBudget);
		System.out.println("ReleaseDate - "+m2.ReleaseDate);
		
		
		

	}

}
