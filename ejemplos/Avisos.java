public class Avisos {
    public static void main(String[] args) {
        final String ESC = "\u001B[";
        final String RESET = ESC + "0m";
        System.out.println(ESC + "1;32m✓ Correcto" + RESET);
        System.out.println(ESC + "3;33mRevisa la entrada" + RESET);
        System.out.println(ESC + "97;41m ERROR " + RESET);
        System.out.println(ESC + "38;2;40;160;210mAzul RGB" + RESET);
        System.out.println("Texto normal");
    }
}
