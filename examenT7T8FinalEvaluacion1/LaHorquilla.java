package examenT7T8FinalEvaluacion1;

import java.util.Random;

public class LaHorquilla {
    // Constantes
    static final int FILAS = 5;
    static final int COLUMNAS = 7;
    static final char LIBRE = '.';
    static final char ORDENADOR = 'X';
    static final char PERSONA = 'O';

    /**
     * Crear un tablero con todas las casillas libres
     * @return el tablero.
     */
    public static char[][] crearTablero() {
        char[][] tablero = new char[FILAS][COLUMNAS];
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                tablero[fila][columna] = LIBRE;
            }
        }

        return tablero;
    }

    /**
     * Pinta el tablero por pantalla en su estado actual
     * 
     * @param tablero Array bidimensional representando el tablero
     */
    public void mostrarTablero(char[][] tablero) {
        System.out.println("  1 2 3 4 5 6 7");
        for (int fila = 0; fila < FILAS; fila++) {
            System.out.print(fila + 1);  // Pinta el número de fila actual
            for (char casilla : tablero[fila]) {
                System.out.print(" " + casilla);
            }
            System.out.println();
        }
    }

    /**
     * Deja caer una ficha en el tablero, en la columna dada.
     * 
     * @param tablero estado actual del tablero
     * @param columna columna en la que se hace la jugada
     * @param ficha ficha jugada
     */
    public static void dejarCaer(char[][] tablero, int columna, char ficha) {
        int fila = FILAS - 1;
        while (tablero[fila][columna] != LIBRE) {
            fila--;
        }

        tablero[fila][columna] = ficha;
    }

    public int elegirColumna(char[][] tablero, char ficha) {
        // variables
        int columna;

        // Se elige la columna en función de si juego el ordenador o la persona
        if (ficha == ORDENADOR) {
            Random rand = new Random();
            do {
                columna = rand.nextInt(COLUMNAS);
            } while (tablero[0][columna] != LIBRE);
            System.out.printf("Ordenador (X): columna %d.%n", columna + 1);
            return columna;
        }

        while (true) {
            System.out.print("Tu turno (O). Elige columna (1-7): ");
            try {
                columna = Integer.parseInt(System.console().readLine()) - 1;
            } catch (NumberFormatException nfe) {
                System.out.println("Introduce un número entero.");
                continue;
            }
            if (columna < 0 || columna >= COLUMNAS) {
                System.out.println("Elige una columna entre 1 y 7.");
            } else if (tablero[0][columna] != LIBRE) {
                System.out.println("Esa columna está llena.");
            } else {
                return columna;
            }
        }
    }

    /**
     * Comprueba si se da la condición de victoria para la última ficha jugada.
     * 
     * @param tablero estado actual del tablero.
     * @param ficha ficha (jugador) a comprobar.
     * @return verdadero si hay horquilla (condición de victoria), falso en otro caso.
     */
    private boolean hayHorquilla(char[][] tablero, char ficha) {
        // La barra de la T ocupa tres columnas. Su centro puede tener el tallo arriba o abajo.
        for (int fila = 0; fila < FILAS; fila++) {
            // Se busca el centro de la barra de la T, por lo que no se incluye ni la primera ni la última columna en el for
            for (int centro = 1; centro < COLUMNAS - 1; centro++) {
                char izqBarraT = tablero[fila][centro - 1];
                char centroBarraT = tablero[fila][centro];
                char derBarraT = tablero[fila][centro + 1];
                if (izqBarraT == ficha && centroBarraT == ficha && derBarraT == ficha) {
                    // Se ha encontrado una barra candidata, hay que comprobar si existe el tallo arriba o abajo:
                    boolean talloArriba = fila > 0 && tablero[fila - 1][centro] == ficha;
                    boolean talloAbajo = fila < FILAS - 1 && tablero[fila + 1][centro] == ficha;
                    if (talloAbajo || talloArriba) {
                        return true;
                    }
                }
            }
        }
        return false;
    }


    void main() {
        // Variables
        char[][] tablero = crearTablero();
        char ficha = ORDENADOR;

        // Titulo
        System.out.println("LA HORQUILLA");
        System.out.println("============");

        // Pinta el tablero inicial vacío
        mostrarTablero(tablero);

        // Turnos del juego
        for (int turno = 1; turno <= FILAS * COLUMNAS; turno++) {
            // Jugada
            int columna = elegirColumna(tablero, ficha);
            dejarCaer(tablero, columna, ficha);
            mostrarTablero(tablero);

            // Comprobación de condición de victoria
            if (hayHorquilla(tablero, ficha)) {
                System.out.println(ficha == ORDENADOR ? "Gana el ordenador" : "¡Has ganado!");
                return;
            }

            // Cambio de turno
            ficha = (ficha == ORDENADOR) ? PERSONA : ORDENADOR;
        }
        System.out.println("Tablas");
    }

}
