public class Filas {
    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        for (int f = 0; f < m.length; f++) {
            int suma = 0;
            for (int c = 0; c < m[f].length; c++) {
                suma += m[f][c];
            }
            System.out.println(suma);
        }
    }
}
