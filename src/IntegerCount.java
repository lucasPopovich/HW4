/*
 * Write a Java program that generates 100 random integers
 * between 0 and 9 and displays the count for each number.
 * Hints: use an array of 10 integers, say counts, to store the
 * counts for the number of 0s, 1s, ..., 9s.
 */

/**
 * IntegerCount counts the number of integers randomly generated from 0-9
 */
public class IntegerCount {
    public static void main(String[] args) {
        int[] integerCount = new int[10];
        for (int i = 0; i < 100; i++) {
            switch((int) (Math.random() * 10)){ //adds it based on each number
                case 0: integerCount[0]++; break;
                case 1: integerCount[1]++; break;
                case 2: integerCount[2]++; break;
                case 3: integerCount[3]++; break;
                case 4: integerCount[4]++; break;
                case 5: integerCount[5]++; break;
                case 6: integerCount[6]++; break;
                case 7: integerCount[7]++; break;
                case 8: integerCount[8]++; break;
                case 9: integerCount[9]++; break;
            }
        }
        //prints out each integer total
        System.out.printf("""
                Integer Counts:
                0: %s
                1: %s
                2: %s
                3: %s
                4: %s
                5: %s
                6: %s
                7: %s
                8: %s
                9: %s
                """,
                integerCount[0], integerCount[1], integerCount[2], integerCount[3],
                integerCount[4], integerCount[5], integerCount[6],
                integerCount[7], integerCount[8], integerCount[9]);
    }
}
