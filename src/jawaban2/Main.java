package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String lanjut = " ";

        int kendaraanFinal = 0;
        double totalFee = 0.0;

        System.out.println("Welcome to ParkingChan");

        do {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenis = scanner.nextLine();

            Kendaraan kendaraan = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String tipeDurasi = scanner.nextLine();

            if (tipeDurasi.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                scanner.nextLine();
                kendaraan.hitungBiaya(durasi);

            } else if (tipeDurasi.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time: ");
                int masuk = scanner.nextInt();
                System.out.print("Enter exit time : ");
                int keluar = scanner.nextInt();
                scanner.nextLine();
                kendaraan.hitungBiaya(masuk, keluar);

            } else {
                System.out.println("Input durasi tidak valid.");
                continue;
            }

            kendaraan.tampilkanRingkasan();

            kendaraanFinal++;
            totalFee += kendaraan.getTotalBiaya();

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n==== PARKING SUMMARY ====");
        System.out.println("Total Vehicle Final    : " + kendaraanFinal);
        System.out.println("Total Fee : " + totalFee);
        System.out.println("Thank You.....");

        scanner.close();
    }
}