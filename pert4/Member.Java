package pert4;


class Member extends Customer {
    private int poinReward;
    private String level;

    public Member(String nama, String idCustomer, int totalBelanja, int poinReward, String level) {
        super(nama, idCustomer, totalBelanja); 
        this.poinReward = poinReward;
        this.level = level;
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Poin Reward: " + this.poinReward + " | Level: " + this.level);
    }
}