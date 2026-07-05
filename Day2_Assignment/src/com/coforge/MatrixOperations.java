package com.coforge;

import java.util.Scanner;

public class MatrixOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        
        int[][] matrix1 = new int[rows][cols];
        int[][] matrix2 = new int[rows][cols];
        
        System.out.println("Enter elements of Matrix 1:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                matrix1[i][j] = sc.nextInt();
        
        System.out.println("Enter elements of Matrix 2:");
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                matrix2[i][j] = sc.nextInt();
        
        int choice;
        do {
            System.out.println("\n--- Matrix Menu ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply (only if cols == rows)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    printMatrix(add(matrix1, matrix2, rows, cols));
                    break;
                case 2:
                    printMatrix(subtract(matrix1, matrix2, rows, cols));
                    break;
                case 3:
                    if (cols == rows)
                        printMatrix(multiply(matrix1, matrix2, rows, cols));
                    else
                        System.out.println("Multiplication not possible with these dimensions");
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
        
        sc.close();
    }
    
    static int[][] add(int[][] m1, int[][] m2, int rows, int cols) {
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = m1[i][j] + m2[i][j];
        return result;
    }
    
    static int[][] subtract(int[][] m1, int[][] m2, int rows, int cols) {
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                result[i][j] = m1[i][j] - m2[i][j];
        return result;
    }
    
    static int[][] multiply(int[][] m1, int[][] m2, int rows, int cols) {
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int sum = 0;
                for (int k = 0; k < cols; k++)
                    sum += m1[i][k] * m2[k][j];
                result[i][j] = sum;
            }
        }
        return result;
    }
    
    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }
}