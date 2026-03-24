package com.pattern.test;

import com.pattern.logic.Pyramid;

public class main {
	public static void main(String args[]) {
//		Test with 5 rows
		System.out.println(" Pattern with 5 rows :");
		Pyramid pyramids_5 = new Pyramid(5);
		pyramids_5.printPattern();
		
		System.out.println();
		
//		Test with 7 rows
		System.out.println(" Pattern with 7 rows :");
		Pyramid pyramid_7 = new Pyramid(7);
		pyramid_7.printPattern();
		
		System.out.println();
		
		
//		Test with 1 rows
		System.out.println(" Pattern with 1 rows :");
		Pyramid pyramid_1 = new Pyramid(1);
		pyramid_1.printPattern();
		
		System.out.println();
		
		
		
	}
}
