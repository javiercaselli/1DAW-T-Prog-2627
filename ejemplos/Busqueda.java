import java.util.Scanner;

public class Busqueda {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {2, 7, 5, 7};
        int buscado = teclado.nextInt();
        int posicion = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                posicion = i;
                break;
            }
        }
        System.out.println("Posición " + posicion);
    }
}
