import java.util.Scanner;
class Problema7{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.print("Ingrese el total de la compra: $");
	double totalCompra = sc.nextDouble();

	double descuento = totalCompra * 0.15;
	double totalPagar = totalCompra - descuento;

	System.out.println("\t---FACTURA---");
	System.out.println("Total de compra: $ "+ totalCompra);
	System.out.println("Decuento (15%): $ " + String.format("%.2f", descuento));
	System.out.println("total a pagar: $" + String.format("%.2f", totalPagar));
	}
}
