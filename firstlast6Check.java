package com.codegnan.Arrays;

public class firstlast6Check {
	
	public static boolean check6(int[] arr) {
		if(arr==null || arr.length==0) {
			return false;
		}else if(arr[0]==6 ||  arr[arr.length-1]==6) {
			return true;
		}else {
			return false;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1= {6,2,3,4,5,4};
			System.out.println(check6(arr1));
		

	}

}
