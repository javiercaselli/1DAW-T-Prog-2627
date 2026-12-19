package tema8Funciones.t08e04BinarioADecimal;

public class BinarioADecimal {
    
    public static int binarioADecimal(String numBinario) {
        // Valor de retorno
        int numDecimal = 0;

        // Recorre el numero binario y va haciendo las operaciones exponenciales que correspondan
        for (int i = 0; i < numBinario.length(); i++) {
            if (numBinario.charAt(i) == '1') {
                numDecimal += Math.powExact(2, numBinario.length() - 1 - i);
            }
        }

        return numDecimal;
    }
}
