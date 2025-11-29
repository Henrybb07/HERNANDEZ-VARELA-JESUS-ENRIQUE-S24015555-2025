import java.util.Scanner;
class Problema_2{
    public static void main (String [] args){
        System.out.println("\t=== Números pares de 1 al 20 ===");
        int contador = 0;
        while (contador < 20){
            contador++;
            if (contador % 2 == 0){
                System.out.println (contador);
            }
        }
    }
}