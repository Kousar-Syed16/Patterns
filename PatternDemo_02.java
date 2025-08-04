package com.codegnan.patterns;

public class PatternDemo_02 {
	
//	public static void printPattern(int n) {
//		for(int i=0; i<n; i++) {
//			for(int j=0; j<n; j++) {
//				System.out.print(j+" ");
//			}
//			System.out.println();
//		}
//	}

	public static void main(String[] args) {
//		int n=10;
//		printPattern(n);
		int rows = 10, columns = 10;
		for (int i=0; i<rows; i++) {
			for (int j=0; j<columns; j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}

}
