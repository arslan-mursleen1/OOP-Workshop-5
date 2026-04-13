package mypack;

import java.util.Scanner;

public class ArrayProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;

        // Taking input with validation (0–100 only)
        for (int i = 0; i < 10; i++) {
            int value;

            do {
                System.out.print("Enter value " + (i + 1) + " (0-100): ");
                value = sc.nextInt();

                if (value < 0 || value > 100) {
                    System.out.println(" Invalid! Please enter between 0 and 100.");
                }

            } while (value < 0 || value > 100);

            arr[i] = value;
            sum += value;
        }

        // Calculations
        double avg = sum / 10.0;
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < 10; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        // Output (formatted)
        System.out.println("\n===== RESULT =====");
        System.out.printf("Average : %.2f\n", avg);
        System.out.println("Highest : " + max);
        System.out.println("Lowest  : " + min);

        sc.close();
    }
}