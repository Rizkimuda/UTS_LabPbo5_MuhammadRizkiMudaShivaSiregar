package jawaban1;

public class Karyawan {
    private String id;
    private String posisi;
    private String nama;
    private double gaji;


    public Karyawan(String id,String posisi, String nama, double gaji) {
        this.id = id;
        this.posisi = posisi;
        this.nama = nama;
        this.gaji = gaji;
    }

    public String getId() {
        return id;
    }
    public String getNama() {
        return nama;
    }
    public String getPosisi() {
        return posisi;
    }
    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }
    public double getGaji() {
        return gaji;
    }
    public void setGaji(double gaji) {
        this.gaji = gaji;
    }


}