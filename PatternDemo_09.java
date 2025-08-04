package com.codegnan.patterns;

public class PatternDemo_09 {

	public static void main(String[] args) {
		int rows = 10, columns = 10;
		for (int i=0; i<rows; i++) {
			for (int j=0; j<columns; j++) {
				System.out.print((char)(106-i)+" ");
			}
			System.out.println();
		}

	}

}
