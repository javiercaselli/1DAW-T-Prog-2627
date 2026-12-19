import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String opcion = teclado.nextLine().trim();
        if (opcion.equalsIgnoreCase("ayuda")) {
            System.out.println("A para alta, B para baja");
        } else {
            switch (opcion) {
                case "A":
                    System.out.println("Alta");
                    break;
                case "B":
                    System.out.println("Baja");
                    break;
                default:
                    System.out.println("Opción desconocida");
            }
        }
    }
}
