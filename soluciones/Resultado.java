import java.util.Locale;

public class Resultado {
    public static void main(String[] args) {
        System.out.printf(Locale.US, "\u001B[1;36mNota %.2f\u001B[0m%n", 8.5);
        System.out.println("Fin");
    }
}
