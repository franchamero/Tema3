package ejercicio17;

import java.util.Scanner;

public class Ejercicio17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double total, tamaño, velocidad, progreso, porcentaje, tiempo;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dime el tamaño total del fichero: ");
		total = sc.nextInt();
		System.out.print("Dime el tamaño actual del fichero: ");
		tamaño = sc.nextInt();
		System.out.print("Dime la velocidad en MB/s del fichero: ");
		velocidad = sc.nextInt();

		progreso = total - tamaño;

		porcentaje = (tamaño / total) * 100.0;
		System.out.println("Llevas un " + porcentaje + "% de la descarga");

		tiempo = progreso / velocidad;
		System.out.println("Te quedan " + tiempo + " segundos para que termine la instalacion");

	}

}
