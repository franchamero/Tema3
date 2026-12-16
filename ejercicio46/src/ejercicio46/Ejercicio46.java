package ejercicio46;

import java.util.Scanner;

public class Ejercicio46 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 0, num2 = 0, num3 = 0, num4 = 50;
		Scanner sc = new Scanner(System.in);

			for (int i = 1; i <= 7; i++) {
				System.out.print("Dime un numero: ");
				num = sc.nextInt();
				num2 += num;
				while ((num < 1 || num > 50)) {
					System.out.print("Nota incorrecta, vuelve a introducirla: ");
					num = sc.nextInt();
				}
				
				if (num3 < num) {
					num3 = num;
				}
				
				if (num4 > num) {
					num4 = num;
				}
			}
		System.out.println("La suma es " + num2);
		System.out.println("El numero mas alto es el " + num3);
		System.out.println("El numero mas bajo es el " + num4);
	}

}
