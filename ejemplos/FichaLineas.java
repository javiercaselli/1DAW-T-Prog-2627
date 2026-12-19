import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class FichaLineas {
    public static void main(String[] args) throws IOException {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Nombre y apellidos > ");
        String nombre = teclado.readLine();
        System.out.print("Edad > ");
        int edad = Integer.parseInt(teclado.readLine().trim());
        System.out.print("Estatura en metros (punto) > ");
        double altura = Double.parseDouble(teclado.readLine().trim());
        System.out.println(nombre + " " + (edad + 1) + " " + altura);
    }
}
