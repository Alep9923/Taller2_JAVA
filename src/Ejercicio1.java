import java.util.Scanner;


public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido a IMC Calculator");
        System.out.println("Con la finalidad de calcular su Índice de Masa Corporal, por favor \ningrese la siguiente información tal como se solicicta:");

        System.out.println("\n");

        System.out.println("Ingrese su masa corporal en Kilogramos (Kg): ");
        double masa = scanner.nextDouble();

        System.out.println("Ingrese su altura en Metros (m): ");
        double altura = scanner.nextDouble();

        double imc = masa/(altura*altura);

        double imc_Int = (int) imc;

        System.out.println("\n");

        System.out.println("Su índice de masa corporal es de: " + imc + ". Redondeado es de: " + imc_Int);

        scanner.close();
        }
    }
