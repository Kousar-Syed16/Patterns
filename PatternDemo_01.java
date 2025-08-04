package com.codegnan.patterns;

public class PatternDemo_01 {
	
//	public static void printPattern(int n) {
//		for(int i=0; i<n; i++) {
//			for(int j=0; j<n; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//	}

	public static void main(String[] args) {
//		int n=10;
//		printPattern(n);
		int rows = 10, columns = 10;
		//Outer for loop - rows
		for (int i = 0; i < rows; i++) {
			//Inner for loop - columns
			for (int j = 0; j < columns; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
