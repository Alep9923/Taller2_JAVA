import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenidos a Comparando Edades");
        System.out.println("\n");

        System.out.println("Ingresa tu nombre");
        String name1 = scanner.nextLine();

        System.out.println("Ingresa tu edad");
        int edad1 = scanner.nextInt();


        System.out.println("Por favor, ingresa el nombre de tu compañer@:");
        String name2 = scanner.next();


        System.out.println("Por favor, ingresa la edad de tu compañer@:");
        int edad2 = scanner.nextInt();

        System.out.println("\n");

        if (edad1 == edad2) {
            System.out.println(name1 + ", tiene la misma edad de " + name2);
        } else if (edad1 > edad2) {
            System.out.println(name1 + " es mayor que "+ name2);
        } else  {
            System.out.println(name2 + " es mayor que "+ name1);
        }




    }
}