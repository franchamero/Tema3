package compresionCadenas;

import java.util.Scanner;

public class CompresionCadenas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra, comprimida = "";
		int compresion = 1, cadena = 1;
		Scanner sc = new Scanner(System.in);

		System.out.print("Dime una palabra: ");
		palabra = sc.next();

		for (int i = 0; i < palabra.length() - 1; i++) {

			if (palabra.charAt(i) == palabra.charAt(i + 1)) {
				compresion++;
			} else {
				comprimida += palabra.charAt(i) + "" + compresion;
				compresion = 1;
			}
		}
		comprimida += palabra.charAt(palabra.length() - 1) + "" + compresion;
		if (comprimida.length() < palabra.length()) {
			System.out.println("La palabra SI esta comprimida");
		} else {
			System.out.println("La palabra NO esta comprimida");
		}
		System.out.println("");
		System.out.println(comprimida);

	}

}
