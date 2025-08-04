package com.codegnan.patterns;

public class PatternDemo_12 {

	public static void main(String[] args) {
		int rows = 5, columns = 5;
		for(int i=0; i<rows; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print((9-j)+" ");
			}
			System.out.println();
		}
	}

}
