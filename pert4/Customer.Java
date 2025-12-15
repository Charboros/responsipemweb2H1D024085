package pert4;


class Customer {
    protected String nama;
    protected String idCustomer;
    protected int totalBelanja;

    public Customer(String nama, String idCustomer, int totalBelanja) {
        this.nama = nama;
        this.idCustomer = idCustomer;
        this.totalBelanja = totalBelanja;
    }

    void tampilkanInfo() {
        System.out.println("Nama: " + this.nama
                + " | ID: " + this.idCustomer
                + " | Total Belanja: Rp " + this.totalBelanja);
    }
}