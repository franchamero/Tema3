package ejercicio10;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double num1,num2,num3;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dame la primera nota: ");
		num1=sc.nextDouble();
		System.out.println("Dame la segunda nota: ");
		num2=sc.nextDouble();
		System.out.println("Dame la tercera nota: ");
		num3=sc.nextDouble();
		
		System.out.println("La media de las notas es "+((num1+num2+num3)/3));
		
		
		

	}

}
