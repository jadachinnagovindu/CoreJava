package com.test;

public class Institute {
	  
	static String Trainer1="chinnaGovindu";
	static String Trainer2="Hari";
	String EmployeeName;
	int EmployeeId;
	String EmployeeDesignation;
	
	
	

	public static void main(String[] args) {
		Institute i=new Institute();
		i.EmployeeName="akhil";
		i.EmployeeId=101;
		i.EmployeeDesignation="Developer";
		System.out.println("EmployeeName - "+ i.EmployeeName);
		System.out.println("EmployeeId - "+ i.EmployeeId);
		System.out.println("EmployeeDesignation - "+i.EmployeeDesignation);
		System.out.println("************************************");
		Institute i1=new Institute();
		i1.EmployeeName="balakrishnudu";
		i1.EmployeeId=102;
		i1.EmployeeDesignation="SDLE";
		
		System.out.println("EmployeeName - "+ i1.EmployeeName);
		System.out.println("EmployeeId - "+ i1.EmployeeId);
		System.out.println("EmployeeDesignation - "+i1.EmployeeDesignation);
		System.out.println("************************************");
		Institute i2=new Institute();
		i2.EmployeeName="madhav";
		i2.EmployeeId=103;
		i2.EmployeeDesignation="Tester";
		System.out.println("EmployeeName - "+ i2.EmployeeName);
		System.out.println("EmployeeId - "+ i2.EmployeeId);
		System.out.println("EmployeeDesignation - "+i2.EmployeeDesignation);
		System.out.println("************************************");
		Institute i3=new Institute();
		i3.EmployeeName="gopi";
		i3.EmployeeId=104;
		i3.EmployeeDesignation="Developer";
		System.out.println("EmployeeName - "+ i3.EmployeeName);
		System.out.println("EmployeeId - "+ i3.EmployeeId);
		System.out.println("EmployeeDesignation - "+i3.EmployeeDesignation);
		System.out.println("************************************");
		Institute i4=new Institute();
		i4.EmployeeName="vardhan";
		i4.EmployeeId=105;
		i4.EmployeeDesignation="Software Trainer";
		System.out.println("EmployeeName - "+ i4.EmployeeName);
		System.out.println("EmployeeId - "+ i4.EmployeeId);
		System.out.println("EmployeeDesignation - "+i4.EmployeeDesignation);

	}

}
