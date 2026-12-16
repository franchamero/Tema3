package ejercicio30;

import java.util.Scanner;

public class Ejercicio30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double peso, factura, pago;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dime que peso maximo facturas con tu maleta 10kg,20kg o 25kg: ");
		factura = sc.nextDouble();
		System.out.print("Dime el peso de tu maleta: ");
		peso = sc.nextDouble();

		pago = (peso - factura) * 12.0;

		if (peso < factura) {
			System.out.println("No tienes que pagar nada");
		} else {
			System.out.println("Tienes que pagar " + pago + "€");
		}

	}

}
