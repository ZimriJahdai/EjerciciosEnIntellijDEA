import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            // Mostrar el menú
            System.out.println("Seleccione una opción:");
            System.out.println("1. Verificar si el número es par o impar");
            System.out.println("2. Verificar si el número es primo");
            System.out.println("3. Adivinar un número entre 1 y 10");
            System.out.println("4. Convertir grados Celsius a Fahrenheit");
            System.out.println("5. Salir");
            System.out.print("Ingrese la opción deseada: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    verificarParImpar(scanner);
                    break;
                case 2:
                    verificarPrimo(scanner);
                    break;
                case 3:
                    adivinarNumero();
                    break;
                case 4:
                    convertirCelsiusAFahrenheit(scanner);
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida, por favor intente nuevamente.");
            }
        } while (opcion != 5);

        scanner.close();
    }

    // Método para verificar si el número es par o impar
    public static void verificarParImpar(Scanner scanner) {
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " es par.");
        } else {
            System.out.println("El número " + numero + " es impar.");
        }
    }

    // Método para verificar si el número es primo
    public static void verificarPrimo(Scanner scanner) {
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        if (esPrimo(numero)) {
            System.out.println("El número " + numero + " es primo.");
        } else {
            System.out.println("El número " + numero + " no es primo.");
        }
    }

    // Método para determinar si un número es primo
    public static boolean esPrimo(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Método para adivinar un número entre 1 y 10
    public static void adivinarNumero() {
        int numeroSecreto = (int) (Math.random() * 10) + 1;
        Scanner scanner = new Scanner(System.in);
        int intento;
        boolean adivinado = false;

        System.out.println("He pensado en un número entre 1 y 10. Intenta adivinarlo.");
        while (!adivinado) {
            System.out.print("Introduce tu intento: ");
            intento = scanner.nextInt();
            if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo. Intenta de nuevo.");
            } else if (intento > numeroSecreto) {
                System.out.println("Demasiado alto. Intenta de nuevo.");
            } else {
                System.out.println("¡Felicidades! Adivinaste el número.");
                adivinado = true;
            }
        }
    }

    // Método para convertir grados Celsius a Fahrenheit
    public static void convertirCelsiusAFahrenheit(Scanner scanner) {
        System.out.print("Ingrese la temperatura en grados Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println(celsius + " grados Celsius son " + fahrenheit + " grados Fahrenheit.");
    }
}
