package com.codegnan.patterns;

public class PalindromicPyramid {
	// Method to print the palindromic number pyramid
    static void printPalindromicPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int space = 1; space <= n - i; space++) {
                System.out.print(" ");
            }

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            // Move to the next line
            System.out.println();
        }
    }
	public static void main(String[] args) {
		 int n = 6; 
	     printPalindromicPyramid(n);
	}

}
