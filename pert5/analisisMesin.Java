package pert5;


public class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] mesinArr = new defaultMesin[5];

        mesinArr[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesinArr[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesinArr[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70.0);
        mesinArr[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesinArr[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80.0);

        System.out.println("=== DATA MESIN MEGATECH ===");

        for (defaultMesin m : mesinArr) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + String.format("%.1f", m.nilaiPerforma()));
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin m : mesinArr) {
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        double maxPerforma = Double.NEGATIVE_INFINITY;
        defaultMesin mesinTerbaik = null;
        for (defaultMesin m : mesinArr) {
            double p = m.nilaiPerforma();
            if (p > maxPerforma) {
                maxPerforma = p;
                mesinTerbaik = m;
            }
        }

        System.out.println();
        System.out.println("=== MESIN PERFORMA TERTINGGI ===");
        if (mesinTerbaik != null) {
            System.out.println(mesinTerbaik.namaMesin + " → " + String.format("%.1f", mesinTerbaik.nilaiPerforma()));
        }

        java.util.Arrays.sort(mesinArr, new java.util.Comparator<defaultMesin>() {
            @Override
            public int compare(defaultMesin a, defaultMesin b) {
                return Double.compare(b.nilaiPerforma(), a.nilaiPerforma());
            }
        });

        System.out.println();
        System.out.println("=== TOP 3 MESIN TERBAIK ===");
        for (int i = 0; i < 3 && i < mesinArr.length; i++) {
            System.out.println((i + 1) + ". " + mesinArr[i].namaMesin + " → " + String.format("%.1f", mesinArr[i].nilaiPerforma()));
        }
    }
}