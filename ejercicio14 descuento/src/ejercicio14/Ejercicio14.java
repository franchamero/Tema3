package ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float precio;
		int descuento;
		
		Scanner sc = new Scanner(System.in);
		
		// A)
//		System.out.println("Dime el precio del producto: ");
//		precio = sc.nextFloat();
//		System.out.println("El precio rebajado al 20% es "+(precio-(precio*0.20))+"€");
		
		// B)
		System.out.println("Dime el precio del producto: ");
		precio = sc.nextFloat();
		System.out.println("Cual es el porcentaje de descuento: ");
		descuento=sc.nextInt();
		System.out.println("El precio rebajado al "+descuento+"% es "+(precio-(precio*(descuento/100.0)))+"€");

	}

}
