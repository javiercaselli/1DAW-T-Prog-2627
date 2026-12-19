public class Presupuesto {
    public static void main(String[] args) {
        final int PRECIO = 3;
        int unidades = 4;
        int saldo = 20;
        saldo = saldo - unidades * PRECIO;
        unidades++;
        saldo -= 2;
        System.out.println("Unidades " + unidades);
        System.out.println("Quedan " + saldo);
    }
}
