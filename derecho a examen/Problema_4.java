import java.util.Scanner;
class Problema_4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\t===Cajero Automático===");
        System.out.println("---¿Desea retirar dinero? (Si/No)");
        String decision = sc.nextLine();
        double saldo = 5000.00;
        while (decision.equalsIgnoreCase("Si") || decision.equalsIgnoreCase("Sí")) {
            System.out.println("Su saldo actual es: $" + saldo);
            System.out.print("¿Cuánto dinero desea retirar?: ");
            double retiro = sc.nextDouble();
            sc.nextLine(); // Limpiador de buffer
            if (retiro > saldo) {
                System.out.println("NO TIENES SUFICIENTE DINERO :( ");
            } else {
                saldo = saldo - retiro;
                System.out.println("Retiro exitoso. Su nuevo saldo es: $" + saldo);
            }
            System.out.println("¿Desea realizar otro retiro? (Si/No)");
            decision = sc.nextLine();
            System.out.println("Okay, gracias por usar el cajero automático. :D");
        }
        sc.close();
    }
}