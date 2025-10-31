package com.codegnan.Arrays;

import java.util.Scanner;

public class MissingRoll {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int[] arr = new int[s];
		for(int i=0 ; i<s ; i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0 ; i<s-1 ;i++) {
			if(arr[i+1]-arr[i]!=1) {
				System.out.println(arr[i]+1);
			}
		}
		

	}

}
