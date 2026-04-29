package com.Rowcolumn;

public class Testdemo1 {

    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {10, 20, 12},
                {7, 8, 9}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        int rowSum = 0;
        int row = 0;

        int columnSum = 0;
        int column = 0;

        // Row sums
        for (int i = 0; i < rows; i++) {
            int sum = 0;

            for (int j = 0; j < cols; j++) {
                sum += matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + " sum = " + sum);

            if (sum > rowSum) {
                rowSum = sum;
                row = i;
            }
        }

        // Column sums
        for (int j = 0; j < cols; j++) {
            int sum = 0;

            for (int i = 0; i < rows; i++) {
                sum += matrix[i][j];
            }

            System.out.println("Column " + (j + 1) + " sum = " + sum);

            if (sum > columnSum) {
                columnSum = sum;
                column = j;
            }
        }

        System.out.println("\nMaximum Row Sum = " + rowSum + " at Row " + (row + 1));
        System.out.println("Maximum Column Sum = " + columnSum + " at Column " + (column + 1));
    }
}