package ejercicio43;

import java.util.Scanner;

public class Ejercicio43 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i3, num1;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime un numero: ");
		num1 = sc.nextInt();

//		A)
//		for(int i=1;i<=10;i++) {
//			System.out.println(""+i);
//		}
//		B)
//		for(int i=1;i<=num1;i++) {
//			System.out.println(""+i);
//		}

//		C)
//	for(int i=1;i<=num1;i+=2) {
//		System.out.println(""+i);
//	}

//		D)
		System.out.print("De cuanto en cuanto quieres el bucle: ");
		i3 = sc.nextInt();

		for (int i = 0; i <= num1; i += i3) {
			System.out.println("" + i);
		}

	}

}
