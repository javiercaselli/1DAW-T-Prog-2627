import java.util.Scanner;

public class Calificacion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int nota = teclado.nextInt();
        if (nota < 0 || nota > 10) {
            System.out.println("Fuera de rango");
        } else if (nota >= 5) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Suspenso");
        }
    }
}
