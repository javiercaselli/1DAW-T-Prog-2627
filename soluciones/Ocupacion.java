public class Ocupacion {
    public static void main(String[] args) {
        final int CAPACIDAD = 12;
        int ocupadas = 7;
        double porcentaje = 100.0 * ocupadas / CAPACIDAD;
        System.out.println(porcentaje);
        System.out.println(ocupadas < CAPACIDAD);
    }
}
