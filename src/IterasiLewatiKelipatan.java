public class IterasiLewatiKelipatan {
    public static void main(String[] args) {
        System.out.println("Angka yang tidak terlewati (bukan kelipatan 3 atau 5):");

        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }

        System.out.println();
    }
}
