import java.util.Scanner;
class Problema18{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("\tIngrese la duración de la llamada en minutos: ");
	int min= sc.nextInt();
	double costo = 0;
	if (min <= 3) {
		costo = 10.00;
	} else {
	costo = 10.00+((min -3) * 1.00);
	}
	System.out.print("\t---COSTO DE LLAMADA--- ");
	System.out.println("Duración: " + min + "minutos");
	System.out.println("Costo total: $" + String.format("%.2f", costo));
	}
}