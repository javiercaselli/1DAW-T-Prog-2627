import java.util.Scanner;

public class Inscripcion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int dorsal = teclado.nextInt();
        teclado.nextLine();
        String nombre = teclado.nextLine();
        System.out.println(dorsal + " - " + nombre);
    }
}
