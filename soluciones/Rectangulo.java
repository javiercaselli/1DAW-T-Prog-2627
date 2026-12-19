import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Rectangulo {
    public static void main(String[] args) throws IOException {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        double base = Double.parseDouble(teclado.readLine());
        double altura = Double.parseDouble(teclado.readLine());
        System.out.println(base * altura + " " + 2 * (base + altura));
    }
}
