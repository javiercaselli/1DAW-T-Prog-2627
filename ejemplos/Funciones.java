public class Funciones {
    public static void main(String[] args) {
        double resultado = media(7, 8);
        mostrar(resultado);
    }

    static double media(int a, int b) {
        return (a + (double) b) / 2;
    }

    static void mostrar(double valor) {
        System.out.println("Media " + valor);
    }
}
