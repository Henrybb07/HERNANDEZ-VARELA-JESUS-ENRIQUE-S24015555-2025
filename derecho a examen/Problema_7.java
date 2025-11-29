import java.util.Scanner;
class Problema_7{
	public static void main (String[] args){
	Scanner sc = new Scanner (System.in);
	System.out.println("\t===TABLAS DE MULTIPLICAR===");
	System.out.println("--Ingrese un número del que desee conocer las tablas del 1 al 10.");
	int num = sc.nextInt();
	for (int i = 1; i < 10; i++){
		int r = num * i;
		System.out.println("--- " + num + " x " + i + " = " + r + " ---");
	}
	sc.close();
	}
}