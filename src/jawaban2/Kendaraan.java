package jawaban2;

public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;
    private double totalBiaya;

    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
    }

    public void hitungBiaya(int durasi) {
        this.durasiParkir = durasi;
        kalkulasiBiaya();
    }

    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasiParkir = jamKeluar - jamMasuk;
        kalkulasiBiaya();
    }

    private void kalkulasiBiaya() {
        double tarifPerJam = 0;

        if (jenisKendaraan.equalsIgnoreCase("Motor")) {
            tarifPerJam = 2000;
        } else if (jenisKendaraan.equalsIgnoreCase("Mobil")) {
            tarifPerJam = 5000;
        } else if (jenisKendaraan.equalsIgnoreCase("Truk")) {
            tarifPerJam = 10000;
        }

        double biaya = durasiParkir * tarifPerJam;

        if (durasiParkir > 5) {
            biaya = biaya - (biaya * 0.10);
        }

        this.totalBiaya = biaya;
    }

    public void tampilkanRingkasan() {
        System.out.println("---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type  : " + jenisKendaraan);
        System.out.println("Parking Time  : " + durasiParkir + " hour(s)");
        System.out.println("Total Fee     : Rp" + totalBiaya);
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }
}