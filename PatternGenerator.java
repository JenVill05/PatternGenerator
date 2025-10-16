// PatternGenerator.java

import java.util.Scanner;

public class PatternGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer (number of rows): ");
        int rows = scanner.nextInt();

        System.out.println("Generated Pattern:");

        for (int i = 1; i <= rows; i++) {
            // Print stars equal to the current row number
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // Move to the next line after each row
            System.out.println();
        }

        scanner.close();
    }
}
