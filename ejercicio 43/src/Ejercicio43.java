import java.util.Scanner;

public class Ejercicio43 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra;
		int n;

		Scanner sc = new Scanner(System.in);

		System.out.print("Dime una palabra: ");
		palabra = sc.next();

		n = palabra.length();

//		A)
//		for(int i=0;i<n;i++) { // si pones <= detecta una posicion de mas que no existe
//			System.out.println("El caracter "+i+" es "+palabra.charAt(i));
//		}

//		B)
		for (int i = n - 1; i >= 0; i--) {
			System.out.println("El caracter " + (i) + " es " + palabra.charAt(i));
		}
	}

}
