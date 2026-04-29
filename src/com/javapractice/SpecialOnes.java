package com.javapractice;

public class SpecialOnes {

	public static void main(String[] args) {
		int[][] arr = {
				{1,0,0},
				{0,1,0},
				{1,0,0}
		};
			int count=0;
			
			int rows = arr.length;
			int cols = arr[0].length;
			
			for(int i=0; i<rows; i++) {
				for(int j=0; j<cols; j++) {
					
					if (arr[i][j]==1) {
						
						int rowCount = 0;
						int colCount = 0;
						
						//count 1's in row
						for(int k=0; k<cols; k++) {
							if(arr[i][k]==1) {
								rowCount++;
							}
							
							}
							
							//count 1's in column
							for(int k=0; k<rows; k++) {
								if (arr[k][j]==1) {
									colCount++;
								}
								}
								
								if(rowCount == 1 && colCount == 1) {
									count++;
									
								}
							}
						}
						
					}
					
					System.out.println("Special 1's found in given matrix is " + count);
			

	}

}
