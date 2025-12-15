package pert8;


public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin;

    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false;
    }

    @Override
    public double hitungGaji(int jamKerja) {
        double total = jamKerja * gajiPerJam;
        System.out.printf("Total gaji %s untuk %d jam kerja: Rp %.0f%n", nama, jamKerja, total);
        return total;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        System.out.printf("Perpanjangan kontrak %s selama %d bulan tercatat.%n", nama, durasiBulan);
    }

    @Override
    public String getStatusCuti() {
        return "Tersedia 5 hari";
    }

    @Override
    public void login(String pin) {
        if (this.pinRahasia.equals(pin)) {
            this.sedangLogin = true;
            System.out.println("Login berhasil. Selamat datang, " + nama + "!");
        } else {
            System.out.println("Login gagal. PIN salah.");
        }
    }

    @Override
    public void logout() {
        if (this.sedangLogin) {
            this.sedangLogin = false;
            System.out.println("Logout berhasil. Sampai jumpa, " + nama + "!");
        } else {
            System.out.println(nama + " belum login.");
        }
    }

    @Override
    public String getRoleAkses() {
        return "Magang IT";
    }

    public String getNama() { return nama; }
    public boolean isSedangLogin() { return sedangLogin; }
}
