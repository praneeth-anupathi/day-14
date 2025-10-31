package com.codegnan.Arrays;

import java.util.Scanner;

public class CommonStart {
	
	public static boolean check(int[] arr1  , int n ,int[] arr2, int s ) {
		if((arr1[0]== arr2[0] ) || (arr1[n-1]==arr2[s-1] )){
			return true;
		}else {
			return false;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enetr arr1 size:");
		int n = sc.nextInt();
		int[] arr1 = new int[n];
		for(int i=0;i<n;i++) {
			
			arr1[i]=sc.nextInt();
		}
		System.out.println("enter arr2:");
		int s = sc.nextInt();
		int[] arr2 = new int[s];
		for(int i=0;i<n;i++) {
			arr2[i]=sc.nextInt();
		}
		System.out.println(check(arr1,n,arr2,s));
	}

}
