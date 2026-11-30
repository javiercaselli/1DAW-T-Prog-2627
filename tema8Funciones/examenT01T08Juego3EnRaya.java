package tema8Funciones;

import java.util.Random;
import java.util.Scanner;

public class examenT01T08Juego3EnRaya {

    /**
     * 
     * @param tablero
     */
    public static void jugadaHumano(String[][] tablero) {
        // CONSTANTES
        final String FICHA_HUMANO = "O";

        // Variables
        int fila = Integer.MAX_VALUE;
        int col = Integer.MAX_VALUE;
        boolean esValida = false;


        // Indica estado de la partida
        System.out.println();
        System.out.println("Turno del humano:");

        // Busca una jugada válida
        while (!esValida) {
            // Busca fila válida (entre 0 y 2)
            while (fila < 0 || fila > 2) {
                try {
                    System.out.print("Introduzca la coordenada de la fila (0-2): ");
                    fila = Integer.parseInt(System.console().readLine());
                } catch (Exception e) {
                }
            }
            // Busca columna válida (entre 0 y 2)
            while (col < 0 || col > 2) {
                try {
                    System.out.print("Introduzca la coordenada de la columna (0-2): ");
                    col = Integer.parseInt(System.console().readLine());
                } catch (Exception e) {
                }
            }

            // Si las coordenadas está libres, plasma la jugada en el tablero
            if (tablero[fila][col] == null) {
                tablero[fila][col] = FICHA_HUMANO;
                esValida = true;
            }
        }

        // Pinta el tablero con la jugada realizada
        pintarTablero(tablero);

        // Cierre scanner
    }

    /**
     * Implementa una jugada del ordenador y pinta el tablero tras finalizar dicha jugada.
     * 
     * @param tablero Array bidimensional (tabla) con la representación del tablero.
     */
    public static void jugadaOrdenador(String[][] tablero) {
        // CONSTANTES
        final String FICHA_ORDENADOR = "X";
        // Variable
        Random rand = new Random();
        boolean esValida = false;

        // Indica estado de la partida
        System.out.println();
        System.out.println("Turno del ordenador:");

        // Busca una jugada válida
        while (!esValida) {
            int fila = rand.nextInt(0, 3);
            int col = rand.nextInt(0, 3);

            if (tablero[fila][col] == null) {
                tablero[fila][col] = FICHA_ORDENADOR;
                esValida = true;
            }
        }

        // Pinta el tablero con la jugada realizada
        pintarTablero(tablero);
    }

    /**
     * Pinta por pantalla el estado actual del tablero.
     * 
     * @param tablero Array bidimensional (tabla) con la representación del tablero.
     */
    public static void pintarTablero(String[][] tablero) {
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero.length; col++) {
                String valorCasilla = (tablero[fila][col] == null) ? " " : tablero[fila][col];
                if (col == 0) {
                    System.out.printf("%d | %s", fila, valorCasilla);
                } else {
                    System.out.printf("  %s", valorCasilla);
                }
            }
            System.out.println();
        }
        System.out.println("   ---------");
        System.out.println("    0  1  2 ");
    }

    /**
     * Comprueba condiciones de finalización: tablas, victoria por raya horizonta, vertical, diagonal o diagonal inversa
     * @param tablero Array bidimensional (tabla) con la representación del tablero.
     * @return verdadero si se cumple alguna condición de finalización, falso en otro caso.
     */
    public static boolean esFinal(String[][] tablero) {
        // Condición de tablas (tablero lleno sin ganador)
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero.length; col++) {
                if (tablero[fila][col] == null) {
                    return false;
                }
            }
        }
        return true;
    }
    

    public static void main(String[] args) {
        // Constante
        final int SIZE = 3;
        
        // Variables
        String[][] tablero = new String[SIZE][SIZE];

        // Titulo
        System.out.println("LAS TRES EN RAYA");
        System.out.println("================");
        System.out.println();

        while (!esFinal(tablero)) {
            // Turno del ordenador
            jugadaOrdenador(tablero);

            // Turno del humano
            jugadaHumano(tablero);
        }
                




    }
}
