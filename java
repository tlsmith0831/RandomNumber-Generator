package Chapter;

import java.util.Scanner;

public class Chapter3 {

	public static void main(String[] args) {
		
			// generate 2 random numbers
			int number1 = (int) (Math.random() * 10);
			int number2 = (int) (Math.random() * 10);
			
			// if number1 is less than number 2, swap
			if (number1 < number2)
				{
					int temp = number2;
						number1 = number2;
						number2 = temp;
				}
			
			// prompt
			
			Scanner input = new Scanner(System.in);
			System.out.println ("What is " + number1 + " - " + number2 + "?");
			
			int answer = input.nextInt();
			
			if (number1 - number2 == answer)
				{
					System.out.println("You are correct! Yay!!");
				}
			else
				{
					System.out.println("You are wrong.\n" + number1 + " - "
							+ number2 + " should be " + (number1 - number2));
				}
			}
}
