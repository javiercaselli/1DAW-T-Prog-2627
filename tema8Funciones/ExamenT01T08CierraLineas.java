package tema8Funciones;

import java.util.Random;
import java.util.Scanner;

public class ExamenT01T08CierraLineas {
    // Constantes globales
    public static int SIZE = 4;
    public static char LIBRE = '.';
    public static char ORDENADOR = 'X';
    public static char HUMANO = 'O';

    /**
     * Inicializa un array bidimensional del tamaño de la constante para implementar el tablero, con todas las posiciones libres.
     * @return el tablero.
     */
    public static char[][] crearTablero() {
        // Variable de retorno
        char[][] tablero = new char[SIZE][SIZE];
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero[0].length; col++) {
                tablero[fila][col] = LIBRE;
            }
        }        

        return tablero;
    }

    /**
     * Método para elegir casilla del tablero, comprobando que sea válida.
     * @param tablero Array que implementa el tablero.
     * @param ficha Ficha del jugador que hace la jugada actual (Odenador o humano)
     * @param sc Scanner para pedir datos por teclado.
     * @return Array de enteros tamaño 2 con la casilla seleccionada.
     */
    public static int[] elegirCasilla(char[][] tablero, char ficha, Scanner sc) {
        // Variables
        int fila, col;
        Random rand = new Random();
        int[] casilla = new int[2];


        if (ficha == ORDENADOR) {
            do {
                fila = rand.nextInt(0, SIZE);
                col = rand.nextInt(0, SIZE);
            } while (tablero[fila][col] != LIBRE);
            System.out.printf("Ordenador (X): fila %d, columna %d.%n", fila + 1, col + 1);
        } else {
            while (true) {
                System.out.print("Tu turno (O). Introduce fila: ");
                fila = sc.nextInt() - 1;
                System.out.print("Introduce columna: ");
                col = sc.nextInt() - 1;
                if (fila < 0 || fila >= SIZE || col < 0 || col >= SIZE) {
                    System.out.println("Fila y columna deben estar entre 1 y 4");
                } else if (tablero[fila][col] != LIBRE) {
                    System.out.println("Esa casilla ya está ocupada");
                } else {
                    break;
                }
            }
        }
        // Forma posible de construir array en el return en las últimas versiones de Java
        // return new int[] {fila, col};

        casilla[0] = fila;
        casilla[1] = col;

        return casilla;
    }

    /**
     * Imprime el tablero por pantalla.
     * 
     * @param tablero el tablero.
     */
    public static void mostrarTablero(char[][] tablero) {
        System.out.println("     1  2  3  4");
        System.out.println("    -----------");
        for (int fila = 0; fila < SIZE; fila ++) {
            System.out.print(fila + 1);
            System.out.print(" |");
            for (char casilla : tablero[fila]) {
                System.out.print("  " + casilla);
            }
            System.out.println();
        }
    }

    /**
     * Comprueba si la jugada realizada suma puntos al jugador que la ha realizado
     * @param tablero estado actual del tablero tras la jugada
     * @param fila fila jugada
     * @param col columna jugada
     * @return Devuelve los puntos obtenidos (0, 1 o 2)
     */
    private static int puntosDeJugada(char[][] tablero, int fila, int col) {
        // Valor de retorno
        int puntos = 0;

        // Variables
        boolean filaCompleta = true;
        boolean colCompleta = true;

        for (int i = 0; i < tablero.length; i++) {
            if (tablero[fila][i] == LIBRE) {
                filaCompleta = false;
            }
            if (tablero[i][col] == LIBRE) {
                colCompleta = false;
            }
        }

        if (filaCompleta) {
            puntos++;
        }
        if (colCompleta) {
            puntos++;
        }

        return puntos;
    }

  
    public static void main(String[] args) {
        // Variables
        Scanner sc = new Scanner(System.in);
        char[][] tablero = crearTablero();
        char ficha = ORDENADOR;
        int puntosX = 0;
        int puntosO = 0;

        // Título y situación inicial
        System.out.println("CIERRA LÍNEAS");
        System.out.println("=============");
        System.out.println();
        mostrarTablero(tablero);
        System.out.println("Marcador: X = 0; O = 0");

        for (int turno = 1; turno <= Math.powExact(SIZE, 2); turno++) {
            int[] casilla = elegirCasilla(tablero, ficha, sc);
            int fila = casilla[0];
            int col = casilla[1];
            tablero[fila][col] = ficha;
            mostrarTablero(tablero);
            int puntos = puntosDeJugada(tablero, fila, col);
            if (ficha == ORDENADOR) {
                puntosX += puntos;
            } else {
                puntosO += puntos;
            }
            System.out.printf("%c suma %d. Marcador: X = %d, O = %d%n", ficha, puntos, puntosX, puntosO);
            ficha = (ficha==ORDENADOR) ? HUMANO : ORDENADOR;
        }
        if (puntosX > puntosO) {
            System.out.println("Gana el ordenador");
        } else if (puntosO > puntosX) {
            System.out.println("¡Has ganado!");
        } else {
            System.out.println("Tablas");
        }

        sc.close();
    }
}
