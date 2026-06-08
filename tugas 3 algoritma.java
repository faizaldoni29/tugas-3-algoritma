import java.util.Scanner;

public class HitungGaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Array Gaji Pokok
        double[] gajiPokok = {5000000, 6500000, 9500000};
        
        // 2. Array Persen Lembur
        double[] persenLembur = {0.30, 0.32, 0.34, 0.36, 0.38};

        System.out.println("=== PROGRAM HITUNG GAJI KARYAWAN ===");
        System.out.print("Input Golongan (A/B/C): ");
        char gol = input.next().charAt(0);
        
        System.out.print("Input Jam Lembur: ");
        int jamLembur = input.nextInt();

        double gaji = 0;
        int indexGaji = -1;

        // 3. Logika IF untuk menentukan index Array Gaji Pokok
        if (gol == 'A' || gol == 'a') {
            indexGaji = 0;
            gaji = gajiPokok[indexGaji];
        } else if (gol == 'B' || gol == 'b') {
            indexGaji = 1;
            gaji = gajiPokok[indexGaji];
        } else if (gol == 'C' || gol == 'c') {
            indexGaji = 2;
            gaji = gajiPokok[indexGaji];
        } else {
            System.out.println("Golongan tidak valid!");
            return; // Menghentikan program jika input salah
        }

        // 4. Logika IF untuk menentukan persentase lembur & hitung lembur
        double totalLembur = 0;
        double persenDigunakan = 0;

        if (jamLembur == 1) {
            persenDigunakan = persenLembur[0];
            totalLembur = persenDigunakan * gaji;
        } else if (jamLembur == 2) {
            persenDigunakan = persenLembur[1];
            totalLembur = persenDigunakan * gaji;
        } else if (jamLembur == 3) {
            persenDigunakan = persenLembur[2];
            totalLembur = persenDigunakan * gaji;
        } else if (jamLembur == 4) {
            persenDigunakan = persenLembur[3];
            totalLembur = persenDigunakan * gaji;
        } else if (jamLembur >= 5) {
            persenDigunakan = persenLembur[4];
            totalLembur = persenDigunakan * gaji;
        } else {
            totalLembur = 0; // Jika tidak lembur
        }

        // 5. Perhitungan Total Gaji Akhir
        double totalGaji = gaji + totalLembur;

        // 6. Cetak Hasil
        System.out.println("\n--- RINCIAN GAJI ---");
        System.out.println("Golongan            : " + gol);
        System.out.println("Gaji Pokok          : Rp " + (int) gaji);
        System.out.println("Jam Lembur          : " + jamLembur + " Jam");
        System.out.println("Persentase Lembur   : " + (persenDigunakan * 100) + "%");
        System.out.println("Gaji Lembur         : Rp " + (int) totalLembur);
        System.out.println("====================");
        System.out.println("Total Diterima      : Rp " + (int) totalGaji);
    }
}