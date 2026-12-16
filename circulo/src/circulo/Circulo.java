package circulo;

public class Circulo {
	String color;
	double radio;

	void imprimir_color() {
		System.out.println(color);
	}

	double obtener_longitud() {
		return 2 * 3.14 * radio;
	}

	double obtener_area() {
		return 3.14 * radio * radio;

	}

	double obtener_diametro() {
		return 2 * radio;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Circulo obj1 = new Circulo();
		obj1.color = "azul";
		obj1.radio = 5;
		
		Circulo obj2 = new Circulo();
		obj2.color = "amarillo";
		obj2.radio = 3;
		
		obj1.imprimir_color();
		System.out.println(obj1.obtener_longitud());
		System.out.println(obj1.obtener_area());
		System.out.println(obj1.obtener_diametro());
		
		obj2.imprimir_color();
		System.out.println(obj2.obtener_longitud());
		System.out.println(obj2.obtener_area());
		System.out.println(obj2.obtener_diametro());
		

	}

}