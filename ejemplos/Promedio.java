import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int suma = 0, cantidad = 0;
        while (teclado.hasNextInt()) {
            int dato = teclado.nextInt();
            if (dato == 0) {
                break;
            }
            if (dato < 0) {
                continue;
            }
            suma += dato;
            cantidad++;
        }
        if (cantidad > 0) {
            System.out.println((double) suma / cantidad);
        } else {
            System.out.println("Sin datos");
        }
    }
}
