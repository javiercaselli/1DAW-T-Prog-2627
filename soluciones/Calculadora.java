import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int a = teclado.nextInt(), b = teclado.nextInt();
        String op = teclado.next();
        switch (op) {
            case "+": System.out.println(a + b); break;
            case "-": System.out.println(a - b); break;
            case "/":
                if (b == 0) {
                    System.out.println("Divisor cero");
                } else {
                    System.out.println((double) a / b);
                }
                break;
            default: System.out.println("Operador desconocido");
        }
    }
}
