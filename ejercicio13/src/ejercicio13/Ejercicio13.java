package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1,num2;
		Scanner sc = new Scanner(System.in);
		// A)	
//		
//		System.out.println("Dame el numero de busquedas: ");
//		num1=sc.nextInt();
//		System.out.println("Hay un total de "+(num1/10)+" paginas");
		
		// B)
//		System.out.println("Dame el numero de busquedas: ");
//		num1=sc.nextInt();
//		System.out.println("Hay un total de "+(num1/20)+" paginas");
		
		// C)
		System.out.println("Dame el numero de busquedas: ");	
		num1=sc.nextInt();
		System.out.println("Dime el numero de paginas por las que quieres el total: ");
		num2=sc.nextInt();
		System.out.println("Hay un total de "+(num1/num2)+" paginas");

	}

}
