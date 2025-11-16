package model;

public class Transaksi {
    //Encapsulation
    private String tanggal;
    private String keterangan;
    private double nominal;
    private String jenis; // Pemasukan / Pengeluaran

    // Constructor
    public Transaksi(String tanggal, String keterangan, double nominal, String jenis) {
        this.tanggal = tanggal;
        this.keterangan = keterangan;
        this.nominal = nominal;
        this.jenis = jenis;
    }

    // Getter & Setter → Encapsulation
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }

    public double getNominal() { return nominal; }
    public void setNominal(double nominal) { this.nominal = nominal; }

    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }

    @Override
    public String toString() {
        return tanggal + " | " + jenis + " | " + keterangan + " | Rp" + nominal;
    }
}
