public class Maximo {
    public static void main(String[] args) {
        int[] datos = {-8, -3, -9, -3};
        int mejor = 0;
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > datos[mejor]) mejor = i;
        }
        System.out.println(datos[mejor] + " en " + mejor);
    }
}
