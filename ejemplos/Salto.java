import java.util.Scanner;

public class Salto {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int edad = teclado.nextInt();
        teclado.nextLine(); // Descarta el resto de la línea de edad.
        String nombre = teclado.nextLine();
        System.out.println(edad + " " + nombre);
    }
}
