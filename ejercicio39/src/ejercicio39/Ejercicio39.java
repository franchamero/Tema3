package ejercicio39;

import java.util.Scanner;

public class Ejercicio39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double num1, num2 = 0;
		int i = 1;
		Scanner sc = new Scanner(System.in);

		do {
			System.out.print("Dime la nota " + i + ":");
			
			num1 = sc.nextDouble();
			while ((num1 < 0) || (num1 > 10)) {
				System.out.print("Nota incorrecta, vuelve a introducirla: ");
				num1 = sc.nextDouble();
			}
			num2 = num2 + num1;
			i++;

		} while (i <= 3);
		System.out.println("La media de las notas es " + (num2 / 3));
	}

}
