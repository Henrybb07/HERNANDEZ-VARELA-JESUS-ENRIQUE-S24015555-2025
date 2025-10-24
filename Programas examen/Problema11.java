import java.util.Scanner;
class Problema11{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\t===Ingrese 3 números distintos===");
	System.out.println("Número 1: ");
	double Num1 = sc.nextDouble();
	System.out.println("Número 2: ");
	double Num2 = sc.nextDouble();
	System.out.println("Número 3: ");
	double Num3 = sc.nextDouble();
	
	double mayor = Math.max(Num1, Math.max(Num2, Num3));
	double menor = Math.min(Num1, Math.min(Num2, Num3));
	double promedio = (Num1 + Num2 + Num3)/3;

	if(Num1 == Num2 && Num2 == Num3) {	
		System.out.println("\t---RESULTADOS---");
		System.out.println("Los 3 números son iguales.");
	}
	else {
		System.out.println("\t---RESULTADOS---");
		System.out.println("El número mayor es: " + mayor);
		System.out.println("El número menor es: " + menor);
		System.out.println("El promedio es: " + String.format("%.2f", promedio));
	}
	}
}
