package pert2;


class BarangMusik {
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    public BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    public BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    void ubahHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        }
    }

    void tampilInfo() {
        System.out.println("Alat musik " + this.nama
                + " | Kode: " + this.kode
                + " | Harga: Rp " + this.harga
                + " | Stok: " + this.stok + " unit");
    }
}