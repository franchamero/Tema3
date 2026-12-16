package ejercicio15;

import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int AÑO=2026;
		int num1,num2,año,mes,dia;
		
		
		Scanner sc = new Scanner(System.in);
		
		//A)
//		System.out.println("En que año nacistes: ");
//		num1 = sc.nextInt();
//		System.out.println("Que año es actualmente: ");
//		num2 = sc.nextInt();
//		
//		año=num2-num1;
//		mes=año*12;
//		dia=año*365;
//		
//		System.out.println(año+" años");
//		System.out.println(mes+" meses");
//		System.out.println(dia+" dias");
		
		//B)
		System.out.println("En que año nacistes: ");
		num1 = sc.nextInt();
		
		año=AÑO-num1;
		mes=año*12;
		dia=año*365;
		
		System.out.println(año+" años");
		System.out.println(mes+" meses");
		System.out.println(dia+" dias");

	}

}
