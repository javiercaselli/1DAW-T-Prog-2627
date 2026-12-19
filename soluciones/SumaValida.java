import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class SumaValida {
    public static void main(String[] args) {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        int cantidad = 0;
        long suma = 0;
        while (cantidad < 3) {
            try {
                String s = teclado.readLine();
                if (s == null) break;
                suma += Integer.parseInt(s.trim());
                cantidad++;
            } catch (NumberFormatException error) {
                System.out.println("Repite el entero");
            } catch (IOException error) {
                System.out.println("Error de lectura");
                break;
            }
        }
        if (cantidad == 3) System.out.println("Suma " + suma);
    }
}
