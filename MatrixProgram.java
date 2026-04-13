package mypack;

import java.util.Scanner;

public class MatrixProgram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, cols;
        System.out.println("\n============================");
        System.out.println("      MATRIX PROGRAM ");
        System.out.println("============================");
        // Taking rows and columns
        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];
        int sum = 0;

        // Taking matrix input
        System.out.println("Enter elements of the matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
                sum += matrix[i][j];
            }
        }

        // Printing matrix
        System.out.println("\nMatrix is:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Printing sum
        System.out.println("\nSum of all elements: " + sum);

        sc.close();
    }
}