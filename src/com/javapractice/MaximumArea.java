package com.javapractice;

public class MaximumArea {

	public static void main(String[] args) {

		int arr[] = { 2, 3, 1, 5, 7, 8, 4 };
		int n = arr.length;
		int maxArea = 0;

		for (int i = 0; i < n; i++) {

			int height = arr[i];
			int left = i - 1;
			int right = i + 1;
			int count = 1;

			while (left > 0) {
				int leftheight = arr[left];
				if (height < leftheight) {
					count++;
				} else {
					break;
				}
				left--;

			}
			while (right < n - 1) {
				int rightheight = arr[right];
				if (height < rightheight) {
					count++;
				} else {
					break;
				}
				right++;
			}

			int area = height * count;

			if (area > maxArea) {
				maxArea = area;

			}
		}

		System.out.println("Maximum continous area = " + maxArea);
	}

}
