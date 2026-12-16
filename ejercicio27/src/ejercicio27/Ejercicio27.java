package ejercicio27;

import java.util.Scanner;

public class Ejercicio27 {
	int ataque, defensa, vitalidad = 1000;
	String nombre;
}

class Ejercicio16 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ataque1, ataque2, vida1, vida2;
		Scanner sc = new Scanner(System.in);

		Ejercicio27 j1 = new Ejercicio27();
		Ejercicio27 j2 = new Ejercicio27();

		// ASIGNACION DE NOMBRE,ATAQUE Y DEFENSA
		System.out.print("Jugador 1 dime tu nombre: ");
		j1.nombre = sc.next();
		System.out.print("Jugador 1 dime tu ataque: ");
		j1.ataque = sc.nextInt();
		System.out.print("Jugador 1 dime tu defensa: ");
		j1.defensa = sc.nextInt();

		System.out.println("");

		System.out.print("Jugador 2 dime tu nombre: ");
		j2.nombre = sc.next();
		System.out.print("Jugador 2 dime tu ataque: ");
		j2.ataque = sc.nextInt();
		System.out.print("Jugador 2 dime tu defensa: ");
		j2.defensa = sc.nextInt();

		System.out.println("");

		// ATAQUES
		ataque1 = j1.ataque - j2.defensa;
		ataque2 = j2.ataque - j1.defensa;

		vida1 = j1.vitalidad - ataque2;
		vida2 = j2.vitalidad - ataque1;

		System.out.println(
				"Jugador 1 ha hecho " + (j1.ataque - j2.defensa) + " de daño --- VITALIDAD de Jugador 2 es " + (vida2));
		System.out.println(
				"Jugador 2 ha hecho " + (j2.ataque - j1.defensa) + " de daño --- VITALIDAD de Jugador 1 es " + (vida1));

		if (vida1 <= 0) {
			System.out.println(j1.nombre+" ha muerto.");
		} else {
			System.out.println(j1.nombre+" sigue vivo");
		}

		if (vida2 <= 0) {
			System.out.println(j2.nombre+" ha muerto.");
		} else {
			System.out.println(j2.nombre+" sigue vivo");
		}
	}
}