import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class EdadSegura {
    public static void main(String[] args) {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            try {
                System.out.print("Edad de 0 a 120 > ");
                String linea = teclado.readLine();
                if (linea == null) break;
                int edad = Integer.parseInt(linea.trim());
                if (edad >= 0 && edad <= 120) {
                    System.out.println("Edad " + edad);
                    break;
                }
                System.out.println("Fuera de rango");
            } catch (NumberFormatException error) {
                System.out.println("Escribe un entero");
            } catch (IOException error) {
                System.out.println("No se pudo leer la entrada");
                break;
            }
        }
    }
}
