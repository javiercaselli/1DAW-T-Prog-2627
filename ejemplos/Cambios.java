public class Cambios {
    public static void main(String[] args) {
        int numero = 4;
        int[] datos = {4};
        cambiar(numero, datos);
        System.out.println(numero + " " + datos[0]);
    }

    static void cambiar(int n, int[] valores) {
        n++;
        valores[0]++;
    }
}
