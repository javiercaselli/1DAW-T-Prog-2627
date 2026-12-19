public class Sala {
    public static void main(String[] args) {
        int[][] sala = {{0, 1, 0}, {1, 1, 0}};
        int libres = 0;
        for (int f = 0; f < sala.length; f++) {
            for (int c = 0; c < sala[f].length; c++) {
                if (sala[f][c] == 0) {
                    libres++;
                    System.out.print("· ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
        System.out.println("Libres " + libres);
    }
}
