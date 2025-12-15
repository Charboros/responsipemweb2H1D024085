package pert7;


public class PaymentTest {

    public static void main(String[] args) {

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");

        EWalletPayment transaksi = new EWalletPayment("OVO", 50000.0, 150000.0);

        System.out.printf("Saldo awal: %.0f%n", transaksi.getBalance());
        System.out.printf("Memproses pembayaran sebesar %.0f...%n", transaksi.getPaymentAmount());

        String hasil = transaksi.processPayment();
        System.out.println(hasil);

        System.out.printf("Sisa saldo: %.0f%n", transaksi.getBalance());
        System.out.println("Detail Transaksi: " + transaksi.getPaymentDetails());
    }
}
