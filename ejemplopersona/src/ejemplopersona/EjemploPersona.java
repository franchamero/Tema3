package ejemplopersona;

public class EjemploPersona {
	String nombre;
	int edad;

	void cumplirAnyos() {
		edad = edad + 1;
	}

	public static void main(String[] args) {
		EjemploPersona pers1;
		pers1 = new EjemploPersona();// Persona pers1 = newPersona();

		pers1.nombre = "Fran";
		pers1.edad = 19;

		System.out.println(pers1.nombre);
		System.out.println(pers1.edad);

		pers1.cumplirAnyos();
		System.out.println("Has cumplido años, tienes " + pers1.edad);
	}

}
