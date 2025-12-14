package com.jagan.learn.java.variables;

public class VariablesScope {

	 static int Country;

	public static void main(String[] args) {

		String city = "Bangalore";

		System.out.println("City name :" + city);

		System.out.println("My country : " + Country);
	}

	void PrintCountryName() {
		
		System.out.println("City name is :" + Country);

	}

}
