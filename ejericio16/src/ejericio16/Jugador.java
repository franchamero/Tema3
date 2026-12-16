package ejericio16;

import java.util.Scanner;

public class Jugador {
	int ataque, defensa, vitalidad = 1000;
	String nombre;
}

class Ejercicio16 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ataque1, ataque2;
		Scanner sc = new Scanner(System.in);

		Jugador j1 = new Jugador();
		Jugador j2 = new Jugador();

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
		
		System.out.println("Jugador 1 ha hecho " + (j1.ataque - j2.defensa) + " de daño --- VITALIDAD de Jugador 2 es "
				+ (j2.vitalidad - ataque1));
		System.out.println("Jugador 2 ha hecho " + (j2.ataque - j1.defensa) + " de daño --- VITALIDAD de Jugador 1 es "
				+ (j1.vitalidad - ataque2));

	}
}
