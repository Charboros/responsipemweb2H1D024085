package pert6;

class PesawatTempur extends KendaraanGalaksi {
    private int jumlahRudal;

    public PesawatTempur(String namaKendaraan, int kapasitasPenumpang, int jumlahRudal) {
        super(namaKendaraan, kapasitasPenumpang);
        this.jumlahRudal = jumlahRudal;
    }

    @Override
    public void aktifkanMesin() {
        if (getLevelEnergi() < 20) {
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    public void jelajah(int jarakKm) {
        int konsumsi = (int) Math.ceil(jarakKm * 3.0);
        if (getLevelEnergi() < konsumsi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarakKm + " km.");
        } else {
            setLevelEnergi(getLevelEnergi() - konsumsi);
            System.out.println("Pesawat tempur menjelajah sejauh " + jarakKm + " km.");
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

    public void tembakRudal(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah tembakan harus positif.");
            return;
        }
        if (jumlahRudal >= jumlah) {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        } else {
            System.out.println("Rudal tidak cukup! (tersisa: " + jumlahRudal + ")");
        }
    }

    public int getJumlahRudal() {
        return jumlahRudal;
    }
}

