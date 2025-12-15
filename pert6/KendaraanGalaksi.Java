package pert6;


abstract class KendaraanGalaksi {
    private String namaKendaraan;
    private int levelEnergi; 
    private int kapasitasPenumpang;

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public int getLevelEnergi() {
        return levelEnergi;
    }

    protected void setLevelEnergi(int levelEnergi) {
        if (levelEnergi < 0) levelEnergi = 0;
        if (levelEnergi > 100) levelEnergi = 100;
        this.levelEnergi = levelEnergi;
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    public final void tampilStatus() {
        System.out.println(getNamaKendaraan() + " | Energi: " + getLevelEnergi() + "% | Kapasitas: " + getKapasitasPenumpang() + " awak");
    }

    public abstract void aktifkanMesin();
    public abstract void jelajah(int jarakKm);
    public abstract void isiEnergi(int jumlah); 
}

