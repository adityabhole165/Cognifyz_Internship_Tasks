package com.CardgameRun.java;

import com.CardGame.CardGame;

public class CardGameRunner {
	public static void main(String args[]) {
		// Create game object from main folder
		CardGame game = new CardGame();
		
		//Welcome message and Rules 
		game.printWecome();
		
		//	Game loop
		boolean playAgain = true;
		
		while(playAgain) {
		
			game.playGame();
			playAgain = game.askPlayAgain();
		}
		
		// Exit Message 
		System.out.println("\n Thanks For Playing ");
		
	}
}
