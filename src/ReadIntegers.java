/*
 * Write a Java program that reads 10 integers then displays
 * them in the reverse of the order in which they were read.
 */

import java.util.Arrays;
import java.util.Scanner;

/**
 * reads 10 integers from the user and saves a reverse of that array
 */
public class ReadIntegers {
    public static void main(String[] args) {
        int[] userArray = new int[10];
        int[] reversedArray = new int[10];
        Scanner in = new Scanner(System.in);//input
        for(int i = 0; i < userArray.length; i++){
            System.out.print("Enter an integer: ");
            userArray[i] = in.nextInt();
            reversedArray[reversedArray.length - (i+1)] = userArray[i]; //saves in the inverse order
        }
        //prints arrays, normal and reversed
        System.out.println("Original Array: " + Arrays.toString(userArray));
        System.out.println("Reversed Array: " + Arrays.toString(reversedArray));

    }
}
