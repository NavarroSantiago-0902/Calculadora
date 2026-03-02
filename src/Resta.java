import java.util.Scanner;

public class Resta {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el primer numero");
        int numA = scanner.nextInt();

        System.out.println("Ingrese el segundo numero");
        int numB = scanner.nextInt();

        int resultado = numA - numB;

        System.out.println("El resultado de la resta es: " + resultado);

        scanner.close();
    }
}
