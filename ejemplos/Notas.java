public class Notas {
    public static void main(String[] args) {
        int[] notas = {8, 4, 9, 7};
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        double media = (double) suma / notas.length;
        System.out.println("Media " + media);
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.println("Índice " + i + " → " + notas[i]);
            }
        }
    }
}
