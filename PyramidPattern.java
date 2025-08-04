package com.codegnan.patterns;

public class PyramidPattern {
	
	public static void pyramidPattern(int n) {
		//Outer for loop control the number of rows
		for (int i=1; i<=n; i++) {
			//Inner for loop 1: print leading spaces for alignment
			//The number of spaces decrease as i increase
			for (int j=i; j<=n-1; j++) {
				System.out.print(" ");
			}
			//Inner for loop 2: print the stars as current row.
			//The number of stars increase with 'i' 2*i-1 formula
			for (int k=1; k<=2*i-1; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int n = 6;
		pyramidPattern(n);

	}

}
