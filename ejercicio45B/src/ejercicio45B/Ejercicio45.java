package ejercicio45B;

import java.util.Scanner;

public class Ejercicio45 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra;
		int a=0,e=0,y=0,o=0,u=0,c=0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dime una palabra: ");
		palabra = sc.next();
		
		for(int i=0;i<palabra.length();i++) {
			if((palabra.charAt(i)=='a')||(palabra.charAt(i)=='A')) {
				a++;
			}else if((palabra.charAt(i)=='e')||(palabra.charAt(i)=='E')) {
				e++;
			}else if((palabra.charAt(i)=='i')||(palabra.charAt(i)=='I')) {
				y++;
			}else if((palabra.charAt(i)=='o')||(palabra.charAt(i)=='O')) {
				o++;
			}else if((palabra.charAt(i)=='u')||(palabra.charAt(i)=='U')) {
				u++;
			}else {
				c++;
			}
		}
		System.out.println("Hay "+a+" a, "+e+" e, "+y+" i, "+o+" o,"+u+" u. TOTAL de vocales "+(a+e+y+o+u));
		System.out.println("Hay "+c+" consonantes");

	}

}
