package tema8Funciones.t08e05DecimalABinario;

public class DecimalABinario {

    public static String decimalAbinario(int numeroDecimal) {
        // Valor de retorno
        String numeroBinario = "";

        // Variable
        String[] digitosBinarios = new String[1000];
        int resto;
        int cociente = numeroDecimal;
        int i = 0;

        while (cociente >= 2) {
            resto = cociente % 2;
            cociente /= 2;
            digitosBinarios[i] = String.valueOf(resto);
            i++;
        }
        digitosBinarios[i] = String.valueOf(cociente);

        // Contruye el binario recorriendo el array de adelante a atrás.
        while (i >= 0) {
            numeroBinario = numeroBinario + digitosBinarios[i];
            i--;
        }

        return numeroBinario;
    }

    public static void main(String[] args) {
        int decimal = 77;
        decimalAbinario(decimal);
    }

    
}
