import java.util.Scanner;

public class KalkulatorSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka desimal kedua: ");
        double angka2 = input.nextDouble();

        System.out.print("Masukkan operator matematika (+, -, *, /): ");
        char operator = input.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Hasil: " + (angka1 + angka2));
                break;
            case '-':
                System.out.println("Hasil: " + (angka1 - angka2));
                break;
            case '*':
                System.out.println("Hasil: " + (angka1 * angka2));
                break;
            case '/':
                if (angka1 == 0 || angka2 == 0) {
                    System.out.println("error: Pembagian tidak dapat dengan nol");
                } else {
                    System.out.println("Hasil: " + (angka1 / angka2));
                }
                break;
            default:
                System.out.println("Operator tidak valid.");
        }

        input.close();
    }
}
