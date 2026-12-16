package ejercicio29;

import java.util.Scanner;

public class Ejercicio29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double peso, altura, imc;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dime cuanto pesas en Kg: ");
		peso = sc.nextDouble();
		System.out.print("Dime cuanto mides en m: ");
		altura = sc.nextDouble();

		imc = peso / Math.pow(altura, 2);

		if (imc < 18.5) {
			System.out.print("Tu nivel de peso es BAJO");
		} else if (imc <= 24.5) {
			System.out.print("Tu nivel de peso es NORMAL");
		} else if (imc <= 29.9) {
			System.out.print("Tu nivel de peso es SOBREPESO");
		} else {
			System.out.print("Tu nivel de peso es OBESIDAD");
		}

		System.out.println("");
		
		System.out.println("" + String.format("%.2f", imc));

	}

}
