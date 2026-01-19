import java.util.Scanner;

public class penyewaanKendaraan {

    Scanner Input = new Scanner(System.in);
    // deklarasi data
    String[] nama = new String[100];
    String[] jenis = new String[100];
    int[] hari = new int[100];
    double[] total = new double[100];
    String[] kategori = new String[100];

    boolean dataAda = false;
    boolean lanjut = true;
    int jumlahSewa = 0;

    // Methot area
    public void mulaiProgram() {
        do {
            pilihanMenu();
            int pilihan = Input.nextInt();
            Input.nextLine();

            switch (pilihan) {
                case 1:
                    inputPenyewaan();
                    break;
                case 2:
                    dataPenyewa();
                    if (lanjut) {
                        ulangiProgram();
                    }
                    break;
                case 3:
                    ringkasan();
                    if (lanjut) {
                        ulangiProgram();
                    }
                    break;
                case 4:
                    lanjut = false;
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (lanjut);

        Input.close();
        System.out.println("Terima kasih sudah percaya dengan kami.");
    }

    // Menu Area
    public void pilihanMenu() {
        System.out.println("=== MENU UTAMA ===");
        System.out.println("1. Menyewa Kendaraan");
        System.out.println("2. Data Penyewa");
        System.out.println("3. Ringkasan Rental");
        System.out.println("4. Keluar");
        System.out.print("Masukan Pilihan Anda (1/2/3/4) = ");
    }

    // inputan untuk1 Penyewa
    public void inputPenyewaan() {
        for (int a = 0; a < 2; a++) {
            System.out.print((jumlahSewa + 1) + ". " + "Nama Penyewa : ");
            nama[jumlahSewa] = Input.nextLine();

            System.out.print("Jenis Kendaraan (Motor/Mobil/Minibus): ");
            jenis[jumlahSewa] = Input.nextLine();

            System.out.print("Jumlah Hari Sewa : ");
            hari[jumlahSewa] = Input.nextInt();
            Input.nextLine();

            double tarif = tarifSewa(jenis[jumlahSewa]);

            total[jumlahSewa] = tarif * hari[jumlahSewa];

            if (hari[jumlahSewa] > 3) {
                double diskon = total[jumlahSewa] * 0.15;
                total[jumlahSewa] = total[jumlahSewa] - diskon;
            }

            kategori[jumlahSewa] = kategori(total[jumlahSewa]);

            System.out.println("Total Biaya : Rp" + total[jumlahSewa]);
            System.out.println("Kategori    : " + kategori[jumlahSewa]);

            jumlahSewa++;
        }
        dataAda = true;
    }

    // Menghitung tarif sewa
    public double tarifSewa(String jk) {
        double tarif = 0;

        switch (jk.toLowerCase()) {
            case "motor":
                tarif = 75000;
                break;
            case "mobil":
                tarif = 250000;
                break;
            case "minibus":
                tarif = 400000;
                break;
            default:
                System.out.println("Jenis tidak dikenal, tarif 0");
        }
        return tarif;
    }

    // Menentukan Kategori penyewa
    public String kategori(double totalBiaya) {
        if (totalBiaya < 300000) {
            return "ekonimis";
        } else if (totalBiaya <= 750000) {
            return "standar";
        } else {
            return "Premium";
        }
    }

    // Menampilkan semua data
    public void dataPenyewa() {
        if (!dataAda) {
            System.out.println("Data belum tersedia.");
        } else {
            System.out.println("\n== DATA PENYEWAAN ==");
            for (int i = 0; i < jumlahSewa; i++) {
                System.out.println((i + 1) + ". " + nama[i] + " | " + jenis[i]
                        + " | " + hari[i] + " hari | Rp" + total[i]
                        + " | " + kategori[i]);
            }
        }
    }

    // Ringkasan Penyewa
    public void ringkasan() {
        if (!dataAda) {
            System.out.println("Ringkasan belum dapat ditampilkan.");
        } else {
            double jumlahTotal = 0;
            for (int i = 0; i < jumlahSewa; i++) {
                jumlahTotal += total[i];
            }

            double rata = jumlahTotal / jumlahSewa;

            System.out.println("Total Penyewaan : " + jumlahSewa);
            System.out.println("Rata-rata Biaya : Rp" + rata);
        }
    }

    // Mengulangi Program
    public void ulangiProgram() {
        System.out.print("kembali ke halaman utama (ya/tidak) ? ");
        String jawab = Input.nextLine();
        if (!jawab.equalsIgnoreCase("ya")) {
            lanjut = false;
        }
    }

    // Menjalankan Code
    public static void main(String[] args) {
        penyewaanKendaraan obj = new penyewaanKendaraan();
        obj.mulaiProgram();
    }
}