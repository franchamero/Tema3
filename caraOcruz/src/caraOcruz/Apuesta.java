package caraOcruz;

import java.util.Random;
import java.util.Scanner;

public class Apuesta {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int aleatorio, elegir, apuesta, puntos = 10;
		Scanner sc = new Scanner(System.in);
		Random azar = new Random();

		

		for (int i = 1; i <= 10; i++) {
			aleatorio = azar.nextInt(1,3);
			do {
				
				System.out.println("---------------");
				System.out.println("Turno " + i + " |||| PUNTOS = " + puntos);
				System.out.println("Elige");
				System.out.println("1)CARA");
				System.out.println("2)CRUZ");
				System.out.println("---------------");
				System.out.print("Dime la opcion: ");
				elegir = sc.nextInt();
				do {
					System.out.print("Cuantos quieres apostar: ");
					apuesta = sc.nextInt();
				} while (apuesta > puntos);

				if (elegir == aleatorio) {
					puntos+= apuesta*2;
					System.out.println("HAS GANADO "+puntos+" puntos");
				} else {
					puntos-= apuesta/2;
					System.out.println("HAS PERDIDO "+puntos+" puntos");
				}
				System.out.println(""+aleatorio);
			} while (puntos <= 0 && puntos >= 500 && i == 10);
			
			if(puntos<=0) {
				System.out.println("Te has quedado sin puntos");
			}else if(puntos>=500) {
				System.out.println("HAS GANADO EL JUEGO (sal del casino ya)");
			}else if(i==10){
				System.out.println("Te has quedado sin turnos, tienes "+puntos+" puntos");
			}
		}

	}

}
