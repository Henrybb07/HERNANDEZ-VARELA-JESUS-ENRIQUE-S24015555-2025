import java.util.Scanner;
class Problema15{
	public static void main (String[]args) {
	Scanner sc = new Scanner (System.in);
	System.out.println("\t===SISTEMA CALIFICACIONES===");
	System.out.println("Ingrese la nota númerica (0.0 - 5.0)");
	double nota= sc.nextDouble();

	if (nota < 0.0 || nota > 5.0) {
		System.out.println("ERROR: LA NOTA DEBE ESTAR ENTRE 0.0 Y 5.0");	
		return;
	}

	String valoracion = "";
	
	if (nota >= 0.0 && nota <= 1.0) {
		valoracion = "P (Pésimo)";
	} else if (nota >= 1.1 && nota <= 2.0) {
		valoracion = "M (Mal)";
	} else if (nota >= 2.1 && nota <= 2.9) {
		valoracion = "T (Regular)";
	} else if (nota >= 3.0 && nota <= 4.0) {
		valoracion = "B (Bien)";
	} else if (nota >= 4.1 && nota <= 5.0) {
		valoracion = "E (Excelente)";
	}

	System.out.println("\t---RESULTADO---");
	System.out.println("Nota numérica: " + nota);
	System.out.println("Valoración: "+ valoracion);
	}
}