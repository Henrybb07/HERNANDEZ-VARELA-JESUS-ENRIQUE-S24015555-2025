import java.util.Scanner;
class Problema14{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\t===CÁLCULO DE COMISIONES===");
	System.out.println("Ingrese el valor de las 4 ventas:");
	System.out.println("Ingrese el valor de la venta 1:");
	double venta1= sc.nextDouble();
	double comision1=0;
	if (venta1 <= 10000000) comision1= venta1 *0.02;
	else if (venta1 > 10000000 && venta1 <15000000) comision1 = venta1* 0.04;
	else if (venta1 >= 15000000) comision1 = venta1 * 0.10;

	System.out.println("Ingrese el valor de la venta 2:");
	double venta2= sc.nextDouble();
	double comision2=0;
	if (venta2 <= 10000000) comision2= venta2 *0.02;
	else if (venta2 > 10000000 && venta2 <15000000) comision2 = venta2* 0.04;
	else if (venta2 >= 15000000) comision2 = venta2 * 0.10;

	System.out.println("Ingrese el valor de la venta 3:");
	double venta3= sc.nextDouble();
	double comision3=0;
	if (venta3 <= 10000000) comision3= venta3 *0.02;
	else if (venta3 > 10000000 && venta3 <15000000) comision3 = venta3* 0.04;
	else if (venta3 >= 15000000) comision3 = venta3 * 0.10;

	System.out.println("Ingrese el valor de la venta 4:");
	double venta4= sc.nextDouble();
	double comision4=0;
	if (venta4 <= 10000000) comision4= venta4 *0.02;
	else if (venta4 > 10000000 && venta4 <15000000) comision4 = venta4* 0.04;
	else if (venta4 >= 15000000) comision4 = venta4 * 0.10;

	double TotalComision = comision1 + comision2 + comision3 + comision4;
	
	System.out.println("---RESUMEN FINAL---");
	System.out.println("Comision venta 1: $" + String.format("%,.0f", comision1));
	System.out.println("Comision venta 2: $" + String.format("%,.0f", comision2));
	System.out.println("Comision venta 3: $" + String.format("%,.0f", comision3));
	System.out.println("Comision venta 4: $" + String.format("%,.0f", comision4));
	System.out.println("Total de comisiones: $" + String.format("%,.0f", TotalComision));
	}
}