package tema8Funciones;

import java.util.Random;
import java.util.Scanner;

public class ExamenT01T08CuatroEsquinas {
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
     * Comprueba la condición de victoria del juego
     * @param tablero Array con el tablero
     * @param ficha Ficha del jugador que ha colocado el último
     * @return Verdadero si se cumple la condición de victoria, falso en otro caso.
     */
    private static boolean hayCuadrado(char[][] tablero, char ficha) {
        // Desde cada esquina superior izquierda miramos una fila abajo, una columa a la derecha, y ambos a la vez (diagonal)
        for (int fila = 0; fila < tablero.length - 1; fila++) {
            for (int col = 0; col < tablero[0].length -1; col++) {
                char casillaActual = tablero[fila][col];
                char casillaALaDerecha = tablero[fila][col + 1];
                char casillaDebajo = tablero[fila + 1][col];
                char casillaAbajoDerecha = tablero[fila +1][col + 1];
                if (casillaActual == ficha && casillaALaDerecha == ficha && casillaDebajo == ficha && casillaAbajoDerecha == ficha) {
                    return true;
                }
            }
        }
        return false;
    }

  
    public static void main(String[] args) {
        // Variables
        Scanner sc = new Scanner(System.in);
        char[][] tablero = crearTablero();
        char ficha = ORDENADOR;

        // Título
        System.out.println("CUATRO ESQUINAS");
        System.out.println("---------------");
        System.out.println();

        for (int turno = 1; turno <= Math.powExact(SIZE, 2); turno++) {
            int[] casilla = elegirCasilla(tablero, ficha, sc);
            int fila = casilla[0];
            int col = casilla[1];
            tablero[fila][col] = ficha;
            mostrarTablero(tablero);
            if (hayCuadrado(tablero, ficha)) {
                if (ficha == ORDENADOR) {
                    System.out.println("Gana el ordenador");
                } else {
                    System.out.println("¡Has ganado!");
                }
                return;
                // Informar de victoria con operador ternario
                //System.out.println(ficha == ORDENADOR ? "Gana el ordenador" : "¡Has ganado!");
            }

            ficha = (ficha==ORDENADOR) ? HUMANO : ORDENADOR;
        }

        sc.close();
    }
}
