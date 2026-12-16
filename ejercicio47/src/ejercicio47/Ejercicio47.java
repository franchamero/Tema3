package ejercicio47;

import java.util.Scanner;

public class Ejercicio47 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 0, num1 = 0, num2 = 10, num3 = 0, j, k, aprobado = 0, suspendido = 0;
		Scanner sc = new Scanner(System.in);

		for (int i = 1; i <= 10; i++) {
			System.out.print("Alumno " + i + " dime tu nota: ");
			num = sc.nextInt();
			while (num < 1 || num > 10) {
				System.out.print("Alumno " + i + " vuelve a decirme tu nota: ");
				num = sc.nextInt();
			}
			if (num1 < num) {
				num1 = num;
				j = i;
			}

			if (num2 > num) {
				num2 = num;
				k = i;
			}

			if (num >= 5) {
				aprobado++;
			} else {
				suspendido++;
			}
			num3 += num;
		}
		System.out.println("La maxima nota " + num1);
		System.out.println("La minima nota " + num2);
		System.out.println("La media " + (num3 / 10));
		System.out.println("Hay " + aprobado + " aprobados");
		System.out.println("Hay " + suspendido + " suspendidos");

	}

}
