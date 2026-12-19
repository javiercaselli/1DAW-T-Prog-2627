public class Multiplos {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i == 11) break;
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
    }
}
