package app;

import utilidades.Estadistica;
import static utilidades.Estadistica.contarDesde;

public class Informe {
    public static void main(String[] args) {
        int[] notas = {4, 5, 7, 9};
        System.out.println(Estadistica.contarDesde(notas, 5));
        System.out.println(contarDesde(notas, 7));
    }
}
