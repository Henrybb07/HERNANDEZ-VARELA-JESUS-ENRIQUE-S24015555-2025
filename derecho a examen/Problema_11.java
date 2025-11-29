import java.util.Scanner;
class Problema_11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // Declarar variables
        double lista[] = new double[8];
        boolean simon = false;
        // solicitar los números al usuario
        for (int i = 0; i < 8; i++){
            System.out.print("Ingrese el número que ocupará el lugar " + (i + 1) + " en la lista: ");
            lista[i] = sc.nextDouble();
        }
        System.out.println("---");
        // Preguntar por el número a buscar
        System.out.print("Ingrese el número a buscar: ");
        double numeroBuscado = sc.nextDouble();

        // Buscar el número en la lista
        for (int i = 0; i < 8; i++){
            if (lista[i] == numeroBuscado){
                System.out.println("El número " + numeroBuscado + " se encuentra en la posición " + (i + 1));
                simon = true;
                break;
            }
        }
        if (!simon){
            System.out.println("Ese número no existe en la lista. *~*");
        }
        sc.close();
    }
}