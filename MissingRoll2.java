package com.codegnan.Arrays;

import java.util.Scanner;

public class MissingRoll2 {

	public static int find(int[] arr,int s) {
		int res=0;
		for(int i=0 ; i<s-1 ;i++) {
			if(arr[i+1]-arr[i]!=1) {
				res=arr[i]+1;
			}
		}
		return res;
	}

		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int[] arr = new int[s];
		for(int i=0 ; i<s ; i++) {
			arr[i]=sc.nextInt();
		}
		
	System.out.println(find(arr,s));	

	}
	

}
