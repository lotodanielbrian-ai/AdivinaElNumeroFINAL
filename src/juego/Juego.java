package juego;

import java.util.Random;

/**
 * Final parcial
 * Introduccion a la Programacion
 * Alumno: Loto Daniel Brian
 * Materia: Desarrollo Web
 *
 * Clase del juego. Guarda el numero secreto y los intentos.
 */
public class Juego {

    private int numeroSecreto;
    private int minimo;
    private int maximo;
    private int intentosMaximos;
    private boolean ganado;

    public Juego() {
        minimo = 1;
        maximo = 100;
        intentosMaximos = 7;
        ganado = false;
        generarNumero();
    }

    // genera el numero aleatorio
    public void generarNumero() {
        Random aleatorio = new Random();
        int rango = maximo - minimo + 1;
        numeroSecreto = aleatorio.nextInt(rango) + minimo;
        ganado = false;
    }

    /**
     * Evalua el numero que ingreso el usuario.
     * 0 = acerto, 1 = muy alto, 2 = muy bajo
     */
    public int evaluarIntento(int numeroIngresado) {
        int respuesta = 0;

        if (numeroIngresado == numeroSecreto) {
            ganado = true;
            respuesta = 0;
        }

        if (numeroIngresado > numeroSecreto) {
            respuesta = 1;
        }

        if (numeroIngresado < numeroSecreto) {
            respuesta = 2;
        }

        return respuesta;
    }

    public int getMinimo() {
        return minimo;
    }

    public int getMaximo() {
        return maximo;
    }

    public int getIntentosMaximos() {
        return intentosMaximos;
    }

    public boolean isGanado() {
        return ganado;
    }

    // metodo extra por si hace falta saber el maximo de intentos
    public void mostrarDatosJuego() {
        System.out.println("Rango: " + minimo + " a " + maximo);
        System.out.println("Intentos maximos: " + intentosMaximos);
    }
}