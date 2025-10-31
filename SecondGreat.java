package com.codegnan.Arrays;

import java.util.Scanner;

public class SecondGreat {
	
	public static int big2(int[] arr , int s) {
		int big= 0;
		int big2=0;
		for(int score : arr) {
			if(score>big) {
				big2=big;
				big=score;
			}else if (score>big2 && score <big) {
				big2=score;
			}
			
			
		}
		return big;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int[] arr = new int[s];
		for(int i=0 ; i<s ; i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println(big2(arr,s));
	}

}
