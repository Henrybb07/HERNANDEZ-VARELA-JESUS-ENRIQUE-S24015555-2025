import java.util.Scanner;
class Problema_10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("\t=== LISTA AL REVÉS. ===");
        double[] lista = new double[10];
        
        // Llenar la lista
        for(int i = 0; i < 10; i++){
            System.out.print("Ingrese un número: ");
            lista[i] = sc.nextDouble();
        }

        // Investir la lista
        for(int i = 9; i >= 0; i--){
            System.out.println(lista[i]);
        }
        sc.close();
    }
}