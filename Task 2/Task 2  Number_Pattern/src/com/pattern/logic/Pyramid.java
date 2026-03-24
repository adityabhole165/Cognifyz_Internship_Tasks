package com.pattern.logic;

public class Pyramid{
	private int rows;
	
	//	Constructor 
	public Pyramid(int rows) {
		if(rows <= 0) {
			throw new IllegalArgumentException("Rows Must be a Positive integer");
		}
		this.rows = rows;

	}
	public String generatePattern() {
		StringBuilder pattern = new StringBuilder();
		// Outer Loop : Each Row From 1 to rows
		for(int i = 1; i<= rows; i++) {
			// Inner Loop 1 : Print Leading Spaces
			for(int space = i; space < rows ; space++) { 
				pattern.append(" ");
			}
			// Inner Loop 2 : print the row number
			for(int j = 1; j<= i; j++) {
				pattern.append(i);
				if(j < i) {
					pattern.append(" ");
				}
			}
			
//			Move to next line 
			if(i < rows ) {
				pattern.append("\n");
			}
		}
		return pattern.toString();
	}
	public void printPattern() {
		System.out.println("Number Pyramid Pattern");
		System.out.println(generatePattern());
		
	}
	
//	getter 
	public int gerRows() {
		return rows;
	}
}