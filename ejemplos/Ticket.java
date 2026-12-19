import java.util.Locale;

public class Ticket {
    public static void main(String[] args) {
        System.out.print("Caja ");
        System.out.println(3);
        System.out.printf(Locale.US, "%-12s %3d %7.2f €%n", "Agua", 2, 2.5);
        System.out.printf(Locale.US, "%-12s %3d %7.2f €%n", "Bocadillo", 1, 3.0);
        System.out.printf("Descuento %d%%%n", 10);
    }
}
