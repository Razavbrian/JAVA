package com;

public class Operations {

	public static int pgcd(int a, int b) {
		// TODO Auto-generated method stub
		while (b !=0) {
			int temp = b;
			b = a%b;
			a = temp;
		}
		return a;
	}

	public static int ppcm(int a, int b) {
		// TODO Auto-generated method stub
		return a*(b/pgcd(a, b));
	}

	public static boolean isPrime(int n) {
		// TODO Auto-generated method stub
		if (n <= 1) return false;
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) return false;
		}
		return true;
	}

	public static long factorial(int n) {
		// TODO Auto-generated method stub
		if (n == 0) return 1;
		return n*factorial(n - 1);
	}


}
