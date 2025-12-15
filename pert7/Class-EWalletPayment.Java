package pert1;
    

public class EWalletPayment implements PaymentMethod {

    private String providerName;    
    private double paymentAmount;   
    private double balance;         

    private static final double TRANSACTION_FEE = 2000.0;

    public EWalletPayment(String providerName, double paymentAmount, double balance) {
        this.providerName = providerName;
        this.paymentAmount = paymentAmount;
        this.balance = balance;
    }

    @Override
    public String processPayment() {
        double totalCost = paymentAmount + getTransactionFee();
        if (balance >= totalCost) {
            balance -= totalCost;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return String.format("Pembayaran dilakukan melalui %s (Nominal: Rp %.0f, Fee: Rp %.0f)",
                providerName, paymentAmount, getTransactionFee());
    }

    @Override
    public double getTransactionFee() {
        return TRANSACTION_FEE;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    public String getProviderName() {
        return providerName;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }
}
