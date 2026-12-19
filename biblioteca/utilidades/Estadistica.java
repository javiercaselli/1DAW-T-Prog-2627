package utilidades;

public class Estadistica {
    public static int contarDesde(int[] datos, int limite) {
        int total = 0;
        for (int n : datos) {
            if (n >= limite) total++;
        }
        return total;
    }
}
