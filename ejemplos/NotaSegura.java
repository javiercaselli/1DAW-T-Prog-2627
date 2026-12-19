import java.util.Scanner;
import java.util.Locale;
import java.util.InputMismatchException;

public class NotaSegura {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);
        while (true) {
            System.out.print("Nota de 0 a 10 (punto decimal) > ");
            if (!teclado.hasNext()) break;
            try {
                double nota = teclado.nextDouble();
                if (nota >= 0 && nota <= 10) {
                    System.out.println("Aceptada " + nota);
                    break;
                }
                System.out.println("Fuera de rango");
            } catch (InputMismatchException error) {
                String incorrecto = teclado.next();
                System.out.println("No es un número válido > " + incorrecto);
            }
        }
    }
}
