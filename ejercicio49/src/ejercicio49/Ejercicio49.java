package ejercicio49;

public class Ejercicio49 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for (int i = 1; i <= 12; i++) {
			switch (i) {
			case 1, 3, 5, 7, 8, 10, 12:
				for (int j = i; j <= i; j++) {
					for (int z = 1; z <= 31; z++) {
						System.out.println("" + z + "/" + j);
					}
				}
				break;
			case 2:
				for (int j = i; j <= i; j++) {
					for (int z = 1; z <= 28; z++) {
						System.out.println("" + z + "/" + j);
					}
				}
				break;
			default:
				for (int j = i; j <= i; j++) {
					for (int z = 1; z <= 30; z++) {
						System.out.println("" + z + "/" + j);
					}

				}
			}

		}

	}
}
