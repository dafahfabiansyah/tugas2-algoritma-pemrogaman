import java.util.Scanner;

public class GajiKaryawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        String golongan = input.next().toUpperCase();

        System.out.print("Masukkan Jam Lembur: ");
        int jamLembur = input.nextInt();

        double gajiPokok = 0;
        double gajiLembur = 0;
        double persentaseLembur = 0;

        // Menentukan Gaji Pokok berdasarkan Golongan
        if (golongan.equals("A")) {
            gajiPokok = 5000000;
        } else if (golongan.equals("B")) {
            gajiPokok = 6500000;
        } else if (golongan.equals("C")) {
            gajiPokok = 9500000;
        } else {
            System.out.println("Golongan tidak valid! Masukkan A, B, atau C.");
            input.close();
            return;
        }

        // Menentukan persentase lembur berdasarkan Jam Lembur
        if (jamLembur == 1) {
            persentaseLembur = 0.30;
        } else if (jamLembur == 2) {
            persentaseLembur = 0.32;
        } else if (jamLembur == 3) {
            persentaseLembur = 0.34;
        } else if (jamLembur == 4) {
            persentaseLembur = 0.36;
        } else if (jamLembur >= 5) {
            persentaseLembur = 0.38;
        }

        // Hitung gaji lembur
        gajiLembur = gajiPokok * persentaseLembur;

        // Total penghasilan
        double totalPenghasilan = gajiPokok + gajiLembur;

        // Output
        System.out.println("\n========== SLIP GAJI KARYAWAN ==========");
        System.out.println("Golongan         : " + golongan);
        System.out.println("Gaji Pokok       : Rp " + String.format("%,.0f", gajiPokok));
        System.out.println("Jam Lembur       : " + jamLembur + " Jam");
        System.out.println("Persentase Lembur: " + (int)(persentaseLembur * 100) + "%");
        System.out.println("Gaji Lembur      : Rp " + String.format("%,.0f", gajiLembur));
        System.out.println("----------------------------------------");
        System.out.println("Total Penghasilan : Rp " + String.format("%,.0f", totalPenghasilan));
        System.out.println("========================================");

        input.close();
    }
}
