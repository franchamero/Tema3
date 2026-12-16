package entradaysalida;

import java.util.Scanner;

public class ejercicio9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1, num2;

		Scanner sc = new Scanner(System.in);

		System.out.println("Dame el primer numero: ");
		num1 = sc.nextInt();
		System.out.println("Dame el segundo numero");
		num2 = sc.nextInt();

		System.out.println("La suma es " + (num1 + num2));
		System.out.println("La resta es " + (num1 - num2));
		System.out.println("La multiplicacion es " + (num1 * num2));
		System.out.println("La division es " + (num1 / num2));
		System.out.println("El resto es " + (num1 % num2));
	}

}
