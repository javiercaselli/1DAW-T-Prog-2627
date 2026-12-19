public class Contador {
    public static void main(String[] args) {
        int[] datos = {0, 3, -2, 8};
        System.out.println(contarPares(datos));
        System.out.println(contarPares(new int[0]));
    }

    static int contarPares(int[] datos) {
        int total = 0;
        for (int n : datos) {
            if (n % 2 == 0) total++;
        }
        return total;
    }
}
