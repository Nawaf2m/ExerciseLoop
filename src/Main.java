import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /* 1.Write a program that prints the numbers from 1 to 100 such that:
        If the number is a multiple of 3, you need to print "Fizz" instead of that number.
        If the number is a multiple of 5, you need to print "Buzz" instead of that number.
        If the number is a multiple of both 3 and 5, you need to print "FizzBuzz"
        instead of that number.*/

        for (int i = 1; i <= 100; i++){
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            }
            else if (i % 3 == 0){
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            }
            else{
                System.out.println(i);
            }
        }

        System.out.println();
        //2.Write a Java program to reverse a string
        System.out.print("Input a string: ");
        String text = in.nextLine();

        System.out.print("Reverse string: ");
        for (int i = 1; i <= text.length(); i++){
            System.out.print(text.charAt(text.length()-i));
        }
        System.out.println();
        System.out.println();
        //3.Write a program to find the factorial value of any number entered
        //through the keyboard.
        System.out.print("Enter a number: ");
        int num = in.nextInt();

        int factorial = num;
        for (int i = num-1; i > 0; i--){
            factorial *= i;
        }
        System.out.println("The factorial of " + num + " is " + factorial);
        System.out.println();
        //4.Two numbers are entered through the keyboard. Write a program to find
        //the value of one number raised to the power of another. (Do not use Java
        //built-in method)
        System.out.print("Enter a number: ");
        int number = in.nextInt();

        System.out.print("Enter the power: ");
        int power = in.nextInt();

        int result = number;
        for (int i = 1; i < power; i++){
            result *= number;
        }

        System.out.println(number + "^" + power + " = " + result);
        System.out.println();
        //5.Write a program that reads a set of integers, and then prints the sum of
        //the even and odd integers.
        System.out.print("Enter how many integers you want to write: ");
        int set = in.nextInt();

        int odd = 0, even = 0, num1;
        for (int i = 0; i < set; i++){
            System.out.print("Enter a number: ");
            num1 = in.nextInt();

            if (num1 % 2 == 0){
                even += num1;
            }
            else{
                odd += num1;
            }
        }

        System.out.println("The sum of even numbers is " + even);
        System.out.println("The sum of odd numbers is " + odd);
        System.out.println();
        //6.Write a program that prompts the user to input a positive integer. It
        //should then output a message indicating whether the number is a prime
        //number.
        System.out.print("Enter positive integer: ");
        int num2 = in.nextInt();

        boolean prime = true;
        for (int i = 2; i <= num2; i++){
            if (num2 != i && num2 % i == 0){
                prime = false;
                break;
            }
        }
        if (prime){
            System.out.println("The number is prime");
        }
        else {
            System.out.println("The number is not prime");
        }
        System.out.println();
        //7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
        //another for loop to print the days (Days 1 -7) for each week.
        for (int i = 1; i <= 4; i++){
            System.out.println("Week " + i);
            for (int j = 1; j <= 7; j++){
                System.out.println("Day " + j);
            }
        }
        //8.Write a program thats check if the word is a palindrome or not. hint: A
        //string is said to be a palindrome if it is the same if we start reading it from
        //left to right or right to left.
        System.out.print("Enter a word: ");
        in.nextLine();
        String word = in.nextLine();

        boolean isPalindrome = true;
        for (int i = 0; i <= word.length() / 2; i++){
            if (word.charAt(i) != word.charAt(word.length() - (i + 1))){
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome){
            System.out.println("The word " + word + " is palindrome");
        }
        else{
            System.out.println("The word " + word + " is not palindrome");
        }
    }
}