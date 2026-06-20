package principal;

import java.util.Scanner;

import juego.Juego;

/**
 * Final parcial
 * Introduccion a la Programacion
 * Alumno: Loto Daniel Brian
 * Materia: Desarrollo Web
 *
 * Programa principal del juego adivina el numero.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Juego juego = new Juego();
        int opcion = 0;
        boolean continuar = true;

        // datos del alumno y materia
        System.out.println("========================================");
        System.out.println("       Final Parcial");
        System.out.println(" Introduccion a la Programacion");
        System.out.println(" Alumno: Loto Daniel Brian");
        System.out.println(" Materia: Desarrollo Web");
        System.out.println("========================================");
        System.out.println();

        System.out.println("=== ADIVINA EL NUMERO ===");
        System.out.println("Bienvenido al juego!!!");
        System.out.println();

        while (continuar == true) {
            mostrarMenu();
            System.out.print("Elija una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    jugar(scanner, juego);
                    break;
                case 2:
                    mostrarInstrucciones(juego);
                    break;
                case 3:
                    System.out.println("Gracias por jugar. Hasta luego.");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // este metodo muestra el menu
    public static void mostrarMenu() {
        System.out.println("-------------------------");
        System.out.println("1. Jugar");
        System.out.println("2. Ver instrucciones");
        System.out.println("3. Salir");
        System.out.println("-------------------------");
    }

    public static void mostrarInstrucciones(Juego juego) {
        int min = juego.getMinimo();
        int max = juego.getMaximo();
        int intentos = juego.getIntentosMaximos();

        System.out.println();
        System.out.println("--- INSTRUCCIONES ---");
        System.out.println("Debe adivinar un numero entre " + min + " y " + max + ".");
        System.out.println("Tiene " + intentos + " intentos para adivinar.");
        System.out.println("El programa dira si el numero es muy alto o muy bajo.");
        System.out.println("Si adivina gana, si no pierde.");
        System.out.println();
    }

    public static void jugar(Scanner scanner, Juego juego) {
        int numeroIngresado = 0;
        int resultado = 0;
        int intentosMaximos = juego.getIntentosMaximos();
        int intentosRestantes = 0;

        juego.generarNumero();

        System.out.println();
        System.out.println("--- NUEVA PARTIDA ---");
        System.out.println("Adivine un numero entre 1 y 100.");
        System.out.println("Intentos disponibles: " + intentosMaximos);
        System.out.println();

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            intentosRestantes = intentosMaximos - intento;

            System.out.print("Intento numero " + intento + " - Ingrese un numero: ");
            numeroIngresado = scanner.nextInt();

            resultado = juego.evaluarIntento(numeroIngresado);

            if (resultado == 0) {
                System.out.println("¡Felicitaciones! Ha adivinado el numero.");
                System.out.println("Gano el juego en el intento " + intento);
                break;
            }

            if (resultado == 1) {
                System.out.println("El numero es demasiado alto.");
            }

            if (resultado == 2) {
                System.out.println("El numero es demasiado bajo.");
            }

            if (juego.isGanado() == false) {
                if (intento < intentosMaximos) {
                    System.out.println("Le quedan " + intentosRestantes + " intentos.");
                }
            }

            System.out.println();
        }

        if (juego.isGanado() == false) {
            System.out.println("Se acabaron los intentos. Usted perdio.");
            System.out.println("Intente de nuevo en otra partida.");
        }
    }
}