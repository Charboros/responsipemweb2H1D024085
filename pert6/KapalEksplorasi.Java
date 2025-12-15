package pert6;


class KapalEksplorasi extends KendaraanGalaksi {
    private int modulScan; 

    public KapalEksplorasi(String namaKendaraan, int kapasitasPenumpang, int modulScan) {
        super(namaKendaraan, kapasitasPenumpang);
        this.modulScan = modulScan;
    }

    @Override
    public void aktifkanMesin() {
        if (getLevelEnergi() < 15) {
            System.out.println("Energi tidak mencukupi untuk memulai ekspedisi!");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    public void jelajah(int jarakKm) {
        int konsumsi = (int) Math.ceil(jarakKm * 2.0);
        if (getLevelEnergi() < konsumsi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarakKm + " km.");
        } else {
            setLevelEnergi(getLevelEnergi() - konsumsi);
            System.out.println("Kapal eksplorasi menjelajah sejauh " + jarakKm + " km.");
        }
    }

    @Override
    public void isiEnergi(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pengisian harus positif.");
            return;
        }
        int sebelum = getLevelEnergi();
        setLevelEnergi(getLevelEnergi() + jumlah);
        System.out.println("Mengisi energi: " + sebelum + "% -> " + getLevelEnergi() + "%");
    }

    public void scanPlanet(String namaPlanet) {
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + modulScan + ".");
    }
}

