import java.util.Scanner;

public class Opcion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;
        do {
            System.out.print("Elige 1 o 2 > ");
            opcion = teclado.nextInt();
        } while (opcion != 1 && opcion != 2);
        System.out.println("Elegida " + opcion);
    }
}
