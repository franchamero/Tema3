void main() {
	int pesomax = Integer.parseInt(IO.readln("Dime el peso maximo que factura tu maleta, 10kg,20kg o 25kg: "));
	int peso = Integer.parseInt(IO.readln("Cuanto pesa tu maleta: "));
	int precio = (peso - pesomax) * 12;
	if (peso < pesomax) {
		IO.println("No tienes que pagar nada");
	} else {
		IO.println("TIenes que pagar " + precio + "€");
	}

}