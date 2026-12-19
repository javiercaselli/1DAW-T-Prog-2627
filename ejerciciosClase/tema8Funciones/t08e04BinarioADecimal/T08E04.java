package tema8Funciones.t08e04BinarioADecimal;

public class T08E04 {

    /**
     * Determina si la cadena que recibe como parámetro es un número binario válido
     * @param numeroBinario Cadena de texto
     * @return "true" si numeroBinario es un número binario correcto, falso en otro caso
     */
    public static boolean esBinario(String numeroBinario) {
        for (int i = 0; i < numeroBinario.length(); i++) {
            if (numeroBinario.charAt(i) != '0' && numeroBinario.charAt(i) != '1') {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String numeroBinario = "";
        boolean correcto = false;

        // Introducimos binario por teclado asegurando que sea correcto.
        while (!correcto) {
            System.out.print("Introduzca el número en binario: ");
            numeroBinario = System.console().readLine();
            correcto = esBinario(numeroBinario);
        }

        System.out.printf("%s en binario es %d en decimal\n", numeroBinario,
                BinarioADecimal.binarioADecimal(numeroBinario));
    }
}
