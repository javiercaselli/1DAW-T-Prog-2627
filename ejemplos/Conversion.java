public class Conversion {
    public static void main(String[] args) {
        int puntos = 11;
        int partidas = 4;
        double mal = puntos / partidas;
        double bien = (double) puntos / partidas;
        int parteEntera = (int) bien;
        boolean supera = bien >= 2.5 && partidas > 0;
        System.out.println(mal + " " + bien + " " + parteEntera);
        System.out.println(supera);
    }
}
