import java.util.Scanner;

public class Perkenalan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama      : ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan NIM       : ");
        String nim = scanner.nextLine();

        System.out.print("Masukkan umur      : ");
        int umur = scanner.nextInt();

        System.out.print("Masukkan tinggi    : ");
        double tinggi = scanner.nextDouble();

        scanner.nextLine(); // buang sisa Enter setelah nextDouble()

        System.out.print("Masukkan asal kota : ");
        String asalKota = scanner.nextLine();
    }
}