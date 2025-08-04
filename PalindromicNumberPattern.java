package com.codegnan.patterns;

public class PalindromicNumberPattern {
	
	public static void palindromicPattern(int n) {
		int i,j;
		for (i=1; i<=n; i++) {
//			for (j=n; j>1; j--) {
////				System.out.print(" ");				
//			}
			for (j=1; j<=i; j++) {
				System.out.print(j);
				System.out.print(" ");
			}
			for (j=i-1; j>=1;j--) {
				System.out.print(j);
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		int n=6;
		palindromicPattern(n);

	}

}
