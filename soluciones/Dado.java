import java.util.Scanner;
import java.util.InputMismatchException;

public class Dado {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        while (teclado.hasNext()) {
            try {
                int n = teclado.nextInt();
                if (n >= 1 && n <= 6) {
                    System.out.println("Cara " + n);
                    break;
                }
                System.out.println("Solo de 1 a 6");
            } catch (InputMismatchException error) {
                teclado.next();
                System.out.println("Se espera un entero");
            }
        }
    }
}
