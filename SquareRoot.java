package com.index;

import java.util.Scanner;

public class SquareRoot {
	public static int squrt(int a) {
		if(a==0||a==1) {
			return a;
		}
		int l = 2,h = a/2;
		int res=0;
		while(l<=h)
		{
			int m =(l+h)/2;
			if(m*m == a) {
				return m;
			}
			else if (m*m<a) {
				l=m+1;
				res = m;
			}
			else {
				h=m-1;
			}
			
		}
		return res;
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to find the square root");
		int a = sc.nextInt();
		System.out.println(squrt(a));
		sc.close();
		
	}
}





