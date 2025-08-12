import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenidos a Participación de Eventos, tu interfaz para ver \nquien entra a tu fiesta");

        System.out.println("Ingresa la edad de la primera persona");
        int edad1 = scanner.nextInt();

        System.out.println("Por favor, ingresa la edad de la segunda persona:");
        int edad2 = scanner.nextInt();

        if (edad1 >= 50 || edad2 >= 50) {
            System.out.println("Uno de los participantes es mayor de 50 años");
        } else if ((edad1 >= 30 && edad1 < 50) && (edad2 >= 30 && edad2 < 50)){
            System.out.println("La edad de ambos invitados son mayores de 30");
        } else if ((edad1 >= 25 && edad1 < 30) && (edad2 >= 25 && edad2 < 30)){
            System.out.println("Los participantes son menores de 30 años");
        } else {
            System.out.println("Los participantes son mayores de 18 años");
        }
    }
}