package expresionesRegulares;

import java.util.Scanner;

public class ExpresionesRegulares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s;
		Scanner sc=new Scanner(System.in);
		s=sc.nextLine();
		
		if (s.matches("abc")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("abc.*")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches(".*abc.*")) {
		System.out.println("Cumple el patrón");
		} else {
		System.out.println("No cumple el patrón");
		}
		
		
		if (s.matches("[aA]bc.*")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("([a-z][A-Z]){5,10}")) { //([a-zA-Z]{5,10})
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("[ab]+")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("#[0-9A-F]{6}")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("([0-9A-F][0-9A-F]:){5}[0-9A-F][0-9A-F]")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("[1-9]|1[0-2]")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}

		if (s.matches("(19\\d{2})|(20\\d{2})")) {
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
		
		if (s.matches("[1-9]|1[0-9]|2[0-9]|3[0-9]")) { // [1-9]|[12][0-9]|3[0-9]
			System.out.println("Cumple el patrón");
			} else {
			System.out.println("No cumple el patrón");
			}
	}

}
