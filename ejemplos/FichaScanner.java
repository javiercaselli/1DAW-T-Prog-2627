import java.util.Scanner;
import java.util.Locale;

public class FichaScanner {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        teclado.useLocale(Locale.US);
        System.out.print("Nombre y apellidos > ");
        String nombre = teclado.nextLine();
        System.out.print("Edad > ");
        int edad = teclado.nextInt();
        System.out.print("Estatura en metros (punto) > ");
        double altura = teclado.nextDouble();
        System.out.println(nombre + " " + (edad + 1) + " " + altura);
    }
}
