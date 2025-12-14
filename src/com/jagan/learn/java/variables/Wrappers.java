package com.jagan.learn.java.variables;

public class Wrappers {
	public static void main(String[] args) {

		byte b;
		short s;
		int i;
		long l;

		float f;
		double d;

		char c;
		boolean bl;

		int department = 5;
		byte totalDepartments = (byte) department;
		
		Integer modules = 5;
		byte totalModules = modules.byteValue();
		
		Integer sales = 2500000; //internally compiler will change this to intrger totalsales = new integer(25000000)
		Integer totalsales = new Integer (250000);

		
		Byte bb;
		Short ss;
		Integer ii;
		Long ll;

		Float ff;
		Double dd;

		Character cc;
		Boolean blbl;
	}

}
