import java.util.Scanner;
import java.util.InputMismatchException;

public class UltimasPlazas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] sala = new int[3][4];
        int libres = sala.length * sala[0].length;
        int turno = 1;
        dibujar(sala);
        while (libres > 0) {
            if (turno == 1) {
                int f = leer(teclado, "Fila", sala.length);
                if (f < 0) return;
                int c = leer(teclado, "Columna", sala[f].length);
                if (c < 0) return;
                if (sala[f][c] != 0) {
                    System.out.println("Plaza ocupada");
                    continue;
                }
                sala[f][c] = 1;
            } else {
                System.out.println("Turno del ordenador");
                jugar(sala, libres);
            }
            libres--;
            dibujar(sala);
            if (gana(sala, turno)) {
                if (turno == 1) System.out.println("Has ganado");
                else System.out.println("Gana el ordenador");
                return;
            }
            turno = 3 - turno; // 1 pasa a 2 y 2 pasa a 1.
        }
        System.out.println("Empate");
    }

    static int leer(Scanner teclado, String nombre, int max) {
        while (true) {
            System.out.print(nombre + " > ");
            if (!teclado.hasNext()) return -1;
            try {
                int valor = teclado.nextInt();
                if (valor >= 1 && valor <= max) return valor - 1;
                System.out.println("Elige de 1 a " + max);
            } catch (InputMismatchException error) {
                teclado.next();
                System.out.println("Escribe un entero");
            }
        }
    }

    static void dibujar(int[][] sala) {
        char[] marcas = {'·', 'X', 'O'};
        System.out.print("  ");
        for (int c = 1; c <= sala[0].length; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
        for (int f = 0; f < sala.length; f++) {
            System.out.print((f + 1) + " ");
            for (int valor : sala[f]) System.out.print(marcas[valor] + " ");
            System.out.println();
        }
    }

    static void jugar(int[][] sala, int libres) {
        int elegido = (int) (Math.random() * libres);
        for (int f = 0; f < sala.length; f++) {
            for (int c = 0; c < sala[f].length; c++) {
                if (sala[f][c] != 0) continue;
                if (elegido == 0) {
                    sala[f][c] = 2;
                    return;
                }
                elegido--;
            }
        }
    }

    static boolean gana(int[][] sala, int jugador) {
        for (int[] fila : sala) {
            boolean completa = true;
            for (int plaza : fila) {
                if (plaza != jugador) {
                    completa = false;
                    break;
                }
            }
            if (completa) return true;
        }
        return false;
    }
}
