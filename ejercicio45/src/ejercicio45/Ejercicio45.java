package ejercicio45;

import java.util.Scanner;

public class Ejercicio45 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra;
		int n,a=0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dime una palabra: ");
		palabra = sc.next();
		
		// el for contador en 1
		for(int i = 1;i<=palabra.length();i++) {
			System.out.println(""+palabra.charAt(i-1)+i);
			if(palabra.charAt(i-1)=='a') {
				a++;
			}
			
		}
		// el for contador en 0
//		for(int i = 0;i<palabra.length();i++) {
//			System.out.println(""+palabra.charAt(i)+i);
//			if(palabra.charAt(i)=='a') {
//				a++;
//			}
//			
//		}
//		
		System.out.println("La palabra "+palabra+" tiene "+a+" a");

	}

}
