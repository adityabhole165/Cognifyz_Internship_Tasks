package com.CardGame;

import java.util.Random;
import java.util.Scanner;

public class CardGame {
    //	Constants
	static final String[] Face= {"", "A" ,"2","3","4","5","6","7","8","9","10","J","Q","K" };
	
	// Card suits for display
	static final String[] Suits = {"♠","♥","♦","♣" };
	static final Random random = new Random();
	static final Scanner sc = new Scanner(System.in);
	
	//	Core Game Logic
	public void playGame() {
		int score = 0;
		int currentCard = drawCard();
		boolean gameOver = false;
		
		System.out.println("\n__________________________________________________________________________________________________________________________________________________");
		System.out.println("                         NEW GAME STARTED                 ");
		System.out.println("____________________________________________________________________________________________________________________________________________________");
		while(!gameOver) {
			String suit = Suits[random.nextInt(4)];
			System.out.println("\n Current Card :["+ Face[currentCard]+ " " + suit+"] (Value: " + currentCard + ")");
			System.out.println("Current Score : " + score);
			System.out.println("_______________________________________________________________________________________________________________________________________________________");
			
			String guess = getPlayerGuess();
			int nextCard = drawCard();
			String nextSuit = Suits[random.nextInt(4)];
			System.out.println(" Next Card : [ " + Face[nextCard] + " "+ nextSuit + "] ( Value :" + nextCard + ")");
			
//			Evaluation of Guess
			if(nextCard == currentCard) {
				System.out.println(" It's a TIE! Cards are Equal . Re-drawing... ");
			} else if(guess.equals("H") && nextCard > currentCard) {
				score++;
				System.out.print(" CORRECT ! The next Card was HIGHER ! +1 point");
			} else if(guess.equals("L") && nextCard < currentCard) {
				score++;
				System.out.print(" CORRECT ! The next Card was HIGHER ! +1 point");
				
			} else {
				System.out.println(" WRONG ! Game Over!");
				gameOver =true;
			}
			currentCard = nextCard;
		}
printFinalScore(score);
	}
	
	//	Draw a Card (1 to 13)
	public int drawCard() {
		return random.nextInt(13) +1;
	}
	
    //	Get H or L from Player 
	public String getPlayerGuess() {
		while(true) {
			System.out.print("Will the next card be Higher(H) or Lower(L) :");
			String input = sc.nextLine().trim().toUpperCase();
			if(input.equals("H") || input.equals("L")) { 
				return input;
			}
			System.out.println("Invalid input ! Please enter H for Higher and L for Lower only ");
		}
	}
	
	//	Welcome Screen and Rules
	public void printWecome() {
		System.out.println("||----------------------------------||");
		System.out.println("||  HIGH OR LOW CARD GUESSING GAME  ||");                     
		System.out.println("||----------------------------------||");
		System.out.println("||   RULES :                        ||");
		System.out.println("||   Rule 1 : A Card is Shown (A=1, ||");
		System.out.println("||    J=11, Q=12, K=13).            ||");
		System.out.println("||   Rule 2 : Guess if Next Card is ||");
		System.out.println("||    HIGHER (H)  or LOWER(L).      ||");
		System.out.println("||   Rule 3 : Correct = +1          ||");
		System.out.println("||   Rule 4 :  Wrong = Game Over !  ||");
		System.out.println("||   Rule 5 : Equal Cards = Tie     ||");
		System.out.println("||    (re-draw)                     ||");
		System.out.println("||----------------------------------||");
	}
	
	//	Final Score 
	public void printFinalScore(int score) {
		System.out.println("\n___________________________________________________________________________________________________________________________________________________________");
		System.out.println("	     GAME OVER         ");
		System.out.println(" ______________________________________________________________________________________________________________________________________________________________");
		
		
		System.out.printf(" Final Score : %d point %s%n " , score, score ==1 ? "" : "s");
	
		if(score == 0) 
			System.out.println(" Better Luck Next Time !");
		else	 if( score <= 3)
			System.out.println(" Nice Try ! Keep Practicing");
		else if(score <= 6)	
			System.out.println(" Good Game ! Well Done !");
		else if (score <= 9)	
		    System.out.println(" Amazing Streak ! You're on Fire");
		else
		    System.out.println(" Legendary ! Are You a Card Shark ?");
		
		System.out.println(" _________________________________________________________________________________________________________________________________________________________________________");	
	}
	
   // Ask to play Again
	 public boolean askPlayAgain() {
		 while(true) {
			 System.out.print("\n Play again (Y/N) : ");
			 String input = sc.nextLine().trim().toUpperCase();
			 if(input.equals("Y")){
				 return true;
			 }
			 if(input.equals("N")) {
				 return false;
			 }
			 System.out.println("Please ENter Y or N");
		 }
	 }
}
