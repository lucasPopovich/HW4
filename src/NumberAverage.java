/*
 * Write a Java program that reads 100 numbers, gets the
 * average of these number, and find how many numbers are
 * above or equal to the average, and how many numbers are
 * below the average
 */

public class NumberAverage {
    public static void main(String[] args) {
        double[] numberArray = new double[100];
        double total = 0;
        for  (int i = 0; i < numberArray.length; i++) {
            numberArray[i] = Math.random() * 100;
            total += numberArray[i];
        }
        double average = total / numberArray.length;
        int aboveAverage = 0;
        int belowAverage = 0;
        for (int i = 0; i < numberArray.length; i++) {
            if (numberArray[i] > average) {
                aboveAverage++;
            } else {
                belowAverage++;
            }
        }
        System.out.println("Average is " + average);
        System.out.println("There are " + aboveAverage + " above average");
        System.out.println("There are " + belowAverage + " below average");
    }
}
