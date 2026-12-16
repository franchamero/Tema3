package ejercicio41;

import java.util.Scanner;

public class Ejercicio41 {
	int ataque, defensa, vitalidad = 1000;
	String nombre;
}

class Ejercicio16 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ataque1, ataque2;
		Scanner sc = new Scanner(System.in);

		Ejercicio41 j1 = new Ejercicio41();
		Ejercicio41 j2 = new Ejercicio41();

		// ASIGNACION DE NOMBRE,ATAQUE Y DEFENSA
		System.out.print("Jugador 1 dime tu nombre: ");
		j1.nombre = sc.next();
		System.out.print("Jugador 2 dime tu nombre: ");
		j2.nombre = sc.next();

		System.out.println("---------");
		System.out.print(j1.nombre + " dime tu ataque: ");
		j1.ataque = sc.nextInt();
		System.out.print(j1.nombre + " dime tu defensa: ");
		j1.defensa = sc.nextInt();

		System.out.println("---------");

		System.out.print(j2.nombre + " dime tu ataque: ");
		j2.ataque = sc.nextInt();
		System.out.print(j2.nombre + " dime tu defensa: ");
		j2.defensa = sc.nextInt();

		System.out.println("---------");

		do {

			// ATAQUES
			ataque1 = j1.ataque - j2.defensa;
			ataque2 = j2.ataque - j1.defensa;

			j1.vitalidad = j1.vitalidad - ataque2;
			j2.vitalidad = j2.vitalidad - ataque1;

			System.out.println(j1.nombre + " ha hecho " + ataque1 + " de daño y le que " + j1.vitalidad + " de vida");
			System.out.println(j2.nombre + " ha hecho " + ataque2 + " de daño y le que " + j2.vitalidad + " de vida");
			System.out.println("---------");
		} while (((j1.vitalidad >= 0) && (j2.vitalidad >= 0)));

		if (j1.vitalidad <= 0) {
			System.out.println(j1.nombre + " ha muerto ¡¡¡" + j2.nombre + " HA GANADO!!!");
		} else if (j2.vitalidad <= 0) {
			System.out.println(j2.nombre + " ha muerto ¡¡¡" + j1.nombre + " HA GANADO!!!");
		}
	}
}