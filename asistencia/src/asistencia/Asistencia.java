package asistencia;

import java.util.Scanner;

public class Asistencia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int SEMANAS_CURSO = 32;
		final double PORCENTAJE = 15.0;
		double perdida, horas, horasTotales;
		int faltas;

		Scanner s = new Scanner(System.in);

		System.out.println("Introduce las horas semanales de la asignatura: ");
		horas = s.nextInt();
		System.out.println("Introduce las faltas de asistencia semanales a la asignatura: ");
		faltas = s.nextInt();
		horasTotales = SEMANAS_CURSO * horas;
		perdida = (faltas / horasTotales) * 100.0;

		if (perdida > PORCENTAJE) {
			System.out.println("pierde la evaluacion continua");
		} else {
			System.out.println("no pierdes");
		}
	}

}
