package WEEK9;

import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        KendaraanListrik[] kendaraan = new KendaraanListrik[4];

        kendaraan[0] = new MobilListrik("Mobil Listrik", 80, 20, 10);
        kendaraan[1] = new MotorListrik("Motor Listrik", 30, 10, 5);
        kendaraan[2] = new MobilListrik("Mobil Listrik", 60, 45, 12);
        kendaraan[3] = new MotorListrik("Motor Listrik", 25, 20, 4);

        double totalWaktu = 0;
        double totalEnergi = 0;

        DecimalFormat dfWaktu = new DecimalFormat("#.###");

        for (KendaraanListrik k : kendaraan) {
            double waktu = k.hitungWaktuPengisian();
            double energi = k.hitungEnergiDibutuhkan();

            String waktuStr = dfWaktu.format(waktu);

            if (k instanceof MobilListrik) {
                System.out.printf("Mobil Listrik -> waktu: %s jam, energi: %.1f kWh%n", waktuStr, energi);
            } else if (k instanceof MotorListrik) {
                System.out.printf("Motor Listrik -> waktu: %s jam, energi: %.1f kWh%n", waktuStr, energi);
            }

            totalWaktu += waktu;
            totalEnergi += energi;
        }

        System.out.println();
        System.out.printf("Total waktu pengisian seluruh kendaraan: %.4f jam%n", totalWaktu);
        System.out.printf("Total energi dibutuhkan: %.1f kWh%n", totalEnergi);
    }
}