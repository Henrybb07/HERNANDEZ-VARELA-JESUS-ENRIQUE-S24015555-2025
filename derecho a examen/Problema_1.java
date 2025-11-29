import java.util.Scanner;
class Problema_1{
	public static void main (String[] args){
		Scanner sc = new Scanner (System.in);
		System.out.println("\t=== Ingreso de Nombres ===");
		String[] nombrecitos = new String[10];
		int contador = 0;
		while (contador < 10){
			System.out.print("Ingrese el nombre de la persona " + (contador + 1) + ":");
			nombrecitos[contador] = sc.nextLine();
			contador++;
		}
		contador = 0;
		System.out.println("La lista de personas es: ");
		while(contador < 10){
		System.out.println (nombrecitos[contador]);
		contador++;
		}
		sc.close();
	}
}