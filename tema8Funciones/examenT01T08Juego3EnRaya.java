package tema8Funciones;

import java.util.Random;

public class examenT01T08Juego3EnRaya {

    /**
     * 
     * @param tablero
     */
    public static boolean jugadaHumano(String[][] tablero) {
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

        // Devuelve si ha ganado
        return esVictoria(tablero, FICHA_HUMANO, fila, col);
    }

    /**
     * Implementa una jugada del ordenador y pinta el tablero tras finalizar dicha jugada.
     * 
     * @param tablero Array bidimensional (tabla) con la representación del tablero.
     */
    public static boolean jugadaOrdenador(String[][] tablero) {
        // CONSTANTES
        final String FICHA_ORDENADOR = "X";
        // Variables
        Random rand = new Random();
        boolean esValida = false;
        int fila = Integer.MAX_VALUE;
        int col = Integer.MAX_VALUE;

        // Indica estado de la partida
        System.out.println();
        System.out.println("Turno del ordenador:");

        // Busca una jugada válida
        while (!esValida) {
            fila = rand.nextInt(0, 3);
            col = rand.nextInt(0, 3);

            if (tablero[fila][col] == null) {
                tablero[fila][col] = FICHA_ORDENADOR;
                esValida = true;
            }
        }

        // Pinta el tablero con la jugada realizada
        pintarTablero(tablero);

        // Devuelve si ha ganado
        return esVictoria(tablero, FICHA_ORDENADOR, fila, col);
        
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
     * Comprueba la condición de tablas
     * @param tablero Array bidimensional (tabla) con la representación del tablero.
     * @return verdadero si se cumple la condición de tablas, falso en otro caso.
     */
    public static boolean esTablas(String[][] tablero) {
        // Condición de tablas (tablero lleno sin ganador)
        for (int fila = 0; fila < tablero.length; fila++) {
            for (int col = 0; col < tablero.length; col++) {
                if (tablero[fila][col] == null) {
                    return false;
                }
            }
        }

        System.out.println("La partida ha finalizado en tablas");
        return true;
    }

    /**
     * 
     * @param tablero
     * @param fichaJugador
     * @param fila
     * @param col
     * @return
     */
    public static boolean esVictoria(String[][] tablero, String fichaJugador, int fila, int col) {
        return (comprobarFila(tablero, fichaJugador, fila) || comprobarColumna(tablero, fichaJugador, col) ||
                    comprobarDiagonal(tablero, fichaJugador) || comprobarDiagonalInversa(tablero, fichaJugador));
    }

    /**
     * 
     * @param tablero
     * @param fichaJugador
     * @return
     */
    private static boolean comprobarDiagonal(String[][] tablero, String fichaJugador) {
        int aciertos = 0;
        for (int i = 0; i < tablero.length; i++) {
            if (fichaJugador.equals(tablero[i][i])) {
                aciertos++;
            }
        }

        return (aciertos == tablero.length);
    }

    /**
     * 
     * @param tablero
     * @param fichaJugador
     * @return
     */
    private static boolean comprobarDiagonalInversa(String[][] tablero, String fichaJugador) {
        int aciertos = 0;
        int j = tablero.length - 1;

        for (int i = 0; i < tablero.length; i++) {
            if (fichaJugador.equals(tablero[i][j])) {
                aciertos++;
                j--;
            }
        }

        return (aciertos == tablero.length);
    }

    /**
     * 
     * @param tablero
     * @param fichaJugador
     * @param fila
     * @return
     */
    private static boolean comprobarFila(String[][] tablero, String fichaJugador, int fila) {
        int aciertos = 0;
        for (int col = 0; col < tablero.length; col++) {
            if (fichaJugador.equals(tablero[fila][col])) {
                aciertos++;
            }
        }

        return (aciertos == tablero.length);
    }

    /**
     * 
     * @param tablero
     * @param fichaJugador
     * @param col
     * @return
     */
    private static boolean comprobarColumna(String[][] tablero, String fichaJugador, int col) {
        int aciertos = 0;
        for (int fila = 0; fila < tablero.length; fila++) {
            if (fichaJugador.equals(tablero[fila][col])) {
                aciertos++;
            }
        }

        return (aciertos == tablero.length);
    }

    

    public static void main(String[] args) {
        // Constante
        final int SIZE = 3;
        final int TURNO_ORDENADOR = 0;
        final int TURNO_HUMANO = 1;
        
        // Variables
        String[][] tablero = new String[SIZE][SIZE];
        int turno = TURNO_ORDENADOR;
        boolean victoria = false;

        // Titulo
        System.out.println("LAS TRES EN RAYA");
        System.out.println("================");
        System.out.println();

        while (!victoria && !esTablas(tablero)) {
            if (turno == TURNO_ORDENADOR) {
                // Turno del ordenador
                victoria = jugadaOrdenador(tablero);
                turno = TURNO_HUMANO;
                if (victoria) {
                    System.out.println("Lo siento, has sido vencido por el ordenador");
                }
            } else {
                // Turno del humano
                victoria = jugadaHumano(tablero);
                turno = TURNO_ORDENADOR;
                if (victoria) {
                    System.out.println("¡Enhorabuena, has ganado la partida!");
                }
            }
        }
                




    }
}
