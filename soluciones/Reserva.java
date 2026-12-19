public class Reserva {
    public static void main(String[] args) {
        int[][] sala = new int[2][3];
        System.out.println(reservar(sala, 0, 2));
        System.out.println(reservar(sala, 0, 2));
        System.out.println(reservar(sala, -1, 0));
    }

    static boolean reservar(int[][] sala, int f, int c) {
        if (f < 0 || f >= sala.length) return false;
        if (c < 0 || c >= sala[f].length) return false;
        if (sala[f][c] != 0) return false;
        sala[f][c] = 1;
        return true;
    }
}
