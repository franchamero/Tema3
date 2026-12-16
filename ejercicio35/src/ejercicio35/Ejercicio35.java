package ejercicio35;

import java.util.Scanner;

public class Ejercicio35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 0, i3, num1;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime un numero: ");
		num1 = sc.nextInt();

//		A)
//		while (i <= 10) {
//			System.out.println("" + i);
//		i++;
//		}

//		B)
//		while (i <= num1) {
//			System.out.println("" + i);
//      i++;
//		}

//		C)
//		while (i <= num1) {
//			System.out.println("" + i);
//			i += 2;
//		}

//		D)
		System.out.print("De cuanto en cuanto quieres el bucle: ");
		i3 = sc.nextInt();

		while (i <= num1) {
			System.out.println("" + i);
			i += i3;
		}

	}

}
