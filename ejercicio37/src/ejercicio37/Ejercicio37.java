package ejercicio37;

import java.util.Scanner;

public class Ejercicio37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1,num2=0,i=1;
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.print("Dime un numero: ");
			num1 = sc.nextInt();
			num2+=num1;
			i++;
		}while(num1!=0);
		
		System.out.println("La media es "+(num2/(i-1)));
		

	}

}
