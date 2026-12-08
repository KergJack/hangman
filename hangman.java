
package hangman;
import java.util.*;
public class hangman 
{
	//declare array
	static String[] words = {"computer", "science", "object","oriented", "katie"};
	public static void main(String[] args) 
	{
		//make scanner
		Scanner input = new Scanner(System.in);
		//variables
		int attempts = 7;
		int missed = 0;
		int cont = 0;
		//do while loop to continue playing game
		do
		{
			//get the random word by calling the getRandomWord method, store in a string
			String gameWord = getRandomWord();
			
			//check will take out
			System.out.println(gameWord);
			//need to print *'s the same size of gameWord
			//make a new array, initialize it with *
			char[] gameArray = new char[gameWord.length()];
			
			//empty string to keep track of previous guessed letters
			String usedLetters = "";

			for(int i = 0; i< gameArray.length; i++)
			{
				gameArray[i] = '*';
				
			}
			//while attempts is greater than 0 and there are still * in the word
			while(attempts > 0 && checkAsterisk(gameArray))
			{
				System.out.println("enter a letter. you have " + attempts + " left ");
				
			
			//loop to print the game array before the user enters the guess
			for(int i = 0; i<gameArray.length; i++)
			{
				System.out.print(gameArray[i]);

			}//while attempts loop
			
			//get the letter from the user
			char guess = input.next().charAt(0);
			
			//if the user guessed a letter they have already used go back to the top
			if(usedLetters.indexOf(guess) != -1)
			{
				System.out.println(guess + " has already been guessed, try again");
				continue;
			}
			//add the letter to usedLetters
			usedLetters+= guess;
			
			//boolean to keep track of correct guess
			boolean correctGuess = false;
			
			//loop through game to check if guess is in the word
			for(int i = 0; i<gameArray.length; i++)
			{
				//if a char in the gameWord equals the guess change the * to the word and change correct guess to true
				if(gameWord.charAt(i) == guess)
				{
					gameArray[i] = guess;
					correctGuess = true;
				}
				
			}
			if(correctGuess == false)
			{
				attempts--;
				missed++;
			}
			
			}
			
			if(checkAsterisk(gameArray) == false)
			{
				//they got the word
				System.out.println("you guessed right! the word is " + gameWord);
			}
			else
			{
				System.out.println("game over! the word was " + gameWord);
			}
			System.out.println("you had " + missed + " misses");
			
			//reset attempts and missed
			missed = 0;
			attempts = 7;
			
			
			
			//ask if they want to continue
			int invalid = 0;
			while(invalid == 0)
			{
			System.out.print("would you like to continue playing. Enter 'y' or 'n'");
			String contInput = input.next();
			
			//if user enters y they play again n they dont
			if(contInput.equals("y"))
			{
				cont = 1;
				invalid = 1;
			}
			else if(contInput.equals("n"))
			{
				cont = 0;
				invalid = 1;
			}
			else
			{
				System.out.println("invalid output try again");
			}
			}
			
		}while(cont == 1);
		
		
		System.out.println("thanks for playing");
	}
	//method to get the random word from the word array, could put in main
	public static String getRandomWord()
	{
		int rand = (int)(Math.random()*words.length);
		return words[rand];
	}
	public static boolean checkAsterisk(char[] array)
	{
		//for each loop for chars
		for(char c: array)
		{
			if(c == '*')
			{
				return true;
			}
		}
		return false;
		
	}
}
