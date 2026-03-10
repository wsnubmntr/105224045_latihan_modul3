import java.util.Scanner;

public class ValidasiPIN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pinBenar = "123456";
        int percobaan = 0;
        boolean sukses = false;

        while (percobaan < 3) {
            System.out.print("Masukkan PIN: ");
            String pinInput = input.nextLine();
            percobaan++;

            if (pinInput.equals(pinBenar)) {
                System.out.println("PIN benar. Akses diberikan.");
                sukses = true;
                break;
            } else {
                System.out.println("PIN salah.");
            }
        }

        if (!sukses) {
            System.out.println("Akun diblokir");
        }

        input.close();
    }
}
