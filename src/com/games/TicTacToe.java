package com.games;

import java.util.Scanner;

public class TicTacToe {

		
		    static char[][] a = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
		    static char player = 'X';

		    public static void main(String[] args) {

		        Scanner scn = new Scanner(System.in);

		        while (true) {

		            displayboard();

		            System.out.println(player + " enter row (0-2): ");
		            int row = scn.nextInt();

		            System.out.println(player + " enter col (0-2): ");
		            int col = scn.nextInt();

		            //Fixed condition
		            if (row < 0 || row > 2 || col < 0 || col > 2 || a[row][col] != ' ') {
		                System.out.println("Invalid move !!!! ");
		                continue;
		            }

		            a[row][col] = player;

		            if (iswin()) {
		                displayboard();
		                System.out.println(player + " won the game !!!!");
		                break;
		            }

		            if (isdraw()) {
		                displayboard();
		                System.out.println("Match is draw!!!!!!");
		                break;
		            }

		            // Switch player
		            player = (player == 'X') ? 'O' : 'X';
		        }

		        scn.close();
		    }

		    public static void displayboard() {
		        System.out.println("--------------");
		        for (char[] a1 : a) {
		            System.out.print("| ");
		            for (char c : a1) {
		                System.out.print(c + " | ");
		            }
		            System.out.println();
		            System.out.println("--------------");
		        }
		    }

		    public static boolean isdraw() {
		        for (char[] a1 : a) {
		            for (char c : a1) {
		                if (c == ' ') {
		                    return false;
		                }
		            }
		        }
		        return true;
		    }

		    public static boolean iswin() {

		        // Rows
		        for (int i = 0; i < 3; i++) {
		            if (a[i][0] == player && a[i][1] == player && a[i][2] == player) {
		                return true;
		            }
		        }

		        // Columns
		        for (int i = 0; i < 3; i++) {
		            if (a[0][i] == player && a[1][i] == player && a[2][i] == player) {
		                return true;
		            }
		        }

		        // Diagonals
		        if (a[0][0] == player && a[1][1] == player && a[2][2] == player) {
		            return true;
		        }

		        if (a[0][2] == player && a[1][1] == player && a[2][0] == player) {
		            return true;
		        }

		        return false;
		    }
		
	

}
