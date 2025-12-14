package com.jagan.learn.java.variables;

public class ExploreWrapperClasses {

	public static void main(String[] args) {
		
//		int age = 129;
//		
//		byte no = (byte) age;
//		//System.out.println(no);
//		
//		byte percentage =87;
//		int totalpercentage =percentage;
//		
//		String mathsMarksstring ="88";
//		byte socialMarkss =82;
//		byte mathMarks =(byte) mathsMarksstring;
//		
//		System.out.println(mathMarks+socialMarkss);
		
		Integer age = 129;
		
		byte no = age.byteValue();
		//System.out.println(no);
		
		byte percentage =87;
		int totalpercentage =percentage;
		
		var mathsMarksstring ="88";
		byte socialMarkss =82;
		byte mathMarks =Byte.valueOf(mathsMarksstring);
		
		System.out.println(mathMarks+socialMarkss);
		
		
		
	}

}
