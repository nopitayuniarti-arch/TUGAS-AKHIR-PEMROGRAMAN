/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package optik;

/**
 *
 * @author NOPITA
 */
import java.util.*;
import java.io.*;

public class OptikApp {

    // ================= KELAS OOP =================
    static class Kacamata {
        private int id;
        private String namaPembeli;
        private String jenisFrame;
        private double minus;
        private int jumlah;
        private double totalHarga;

        public Kacamata(int id, String namaPembeli, String jenisFrame,
                        double minus, int jumlah, double totalHarga) {
            this.id = id;
            this.namaPembeli = namaPembeli;
            this.jenisFrame = jenisFrame;
            this.minus = minus;
            this.jumlah = jumlah;
            this.totalHarga = totalHarga;
        }

        public int getId() {
            return id;
        }

        public String getNamaPembeli() {
            return namaPembeli;
        }

        public String getJenisFrame() {
            return jenisFrame;
        }

        public double getMinus() {
            return minus;
        }

        public int getJumlah() {
            return jumlah;
        }

        public double getTotalHarga() {
            return totalHarga;
        }

        public void setNamaPembeli(String namaPembeli) {
            this.namaPembeli = namaPembeli;
        }

        public void setJenisFrame(String jenisFrame) {
            this.jenisFrame = jenisFrame;
        }

        public void setMinus(double minus) {
            this.minus = minus;
        }

        public void setJumlah(int jumlah) {
            this.jumlah = jumlah;
        }

        public void setTotalHarga(double totalHarga) {
            this.totalHarga = totalHarga;
        }
    }

    // ================= VARIABEL GLOBAL =================
    static ArrayList<Kacamata> data = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static int idBerikutnya = 1;

    static final String FILE_NAME = "data_optik.txt";

    static Map<String, Double> daftarHarga = new LinkedHashMap<>();

    static {
        daftarHarga.put("Frame Biasa", 150000.0);
        daftarHarga.put("Frame Premium", 300000.0);
        daftarHarga.put("Frame Titanium", 500000.0);
        daftarHarga.put("Lensa Anti Radiasi", 250000.0);
        daftarHarga.put("Lensa Photochromic", 450000.0);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        muatData();

        int pilih;

        do {
            menu();
            pilih = inputInt("Pilih Menu : ");

            switch (pilih) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilData();
                    break;
                case 3:
                    ubahData();
                    break;
                case 4:
                    hapusData();
                    break;
                case 5:
                    cariData();
                    break;
                case 6:
                    simpanData();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan Aplikasi Optik.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);
    }

    // ================= MENU =================
    static void menu() {
        System.out.println("\n===================================");
        System.out.println("      APLIKASI OPTIK CONSOLE");
        System.out.println("===================================");
        System.out.println("1. Tambah Data Pembelian");
        System.out.println("2. Tampilkan Semua Data");
        System.out.println("3. Ubah Data");
        System.out.println("4. Hapus Data");
        System.out.println("5. Cari Data");
        System.out.println("6. Simpan ke File");
        System.out.println("0. Keluar");
        System.out.println("===================================");
    }

    // ================= TAMBAH =================
    static void tambahData() {

        System.out.println("\n--- Tambah Data Pembelian ---");

        System.out.print("Nama Pembeli : ");
        String nama = input.nextLine();

        String frame = pilihFrame();

        System.out.print("Minus Mata : ");
        double minus = Double.parseDouble(input.nextLine());

        int jumlah = inputInt("Jumlah Kacamata : ");

        double total = daftarHarga.get(frame) * jumlah;

        data.add(new Kacamata(idBerikutnya, nama, frame,
                minus, jumlah, total));

        System.out.println("Data berhasil ditambahkan.");

        idBerikutnya++;
    }

    // ================= PILIH FRAME =================
    static String pilihFrame() {

        List<String> listFrame = new ArrayList<>(daftarHarga.keySet());

        System.out.println("Daftar Produk:");

        for (int i = 0; i < listFrame.size(); i++) {
            System.out.println((i + 1) + ". "
                    + listFrame.get(i)
                    + " - Rp " + daftarHarga.get(listFrame.get(i)));
        }

        int pilih = inputInt("Pilih Produk : ");

        return listFrame.get(pilih - 1);
    }

    // ================= TAMPIL =================
    static void tampilData() {

        System.out.println("\n===== DATA PEMBELIAN OPTIK =====");

        if (data.isEmpty()) {
            System.out.println("Belum ada data.");
            return;
        }

        System.out.printf("%-5s %-20s %-25s %-10s %-10s %-15s\n",
                "ID", "Nama", "Produk", "Minus", "Jumlah", "Total");

        for (Kacamata k : data) {
            System.out.printf("%-5d %-20s %-25s %-10.1f %-10d Rp%,.0f\n",
                    k.getId(),
                    k.getNamaPembeli(),
                    k.getJenisFrame(),
                    k.getMinus(),
                    k.getJumlah(),
                    k.getTotalHarga());
        }
    }

    // ================= UBAH =================
    static void ubahData() {

        int id = inputInt("Masukkan ID yang akan diubah : ");

        Kacamata k = cariById(id);

        if (k == null) {
            System.out.println("Data tidak ditemukan.");
            return;
        }

        System.out.print("Nama Baru : ");
        k.setNamaPembeli(input.nextLine());

        String frameBaru = pilihFrame();
        k.setJenisFrame(frameBaru);

        System.out.print("Minus Baru : ");
        k.setMinus(Double.parseDouble(input.nextLine()));

        int jumlahBaru = inputInt("Jumlah Baru : ");
        k.setJumlah(jumlahBaru);

        k.setTotalHarga(
                daftarHarga.get(frameBaru) * jumlahBaru);

        System.out.println("Data berhasil diubah.");
    }

    // ================= HAPUS =================
    static void hapusData() {

        int id = inputInt("Masukkan ID yang akan dihapus : ");

        Kacamata k = cariById(id);

        if (k == null) {
            System.out.println("Data tidak ditemukan.");
            return;
        }

        data.remove(k);

        System.out.println("Data berhasil dihapus.");
    }

    // ================= CARI =================
    static void cariData() {

        System.out.print("Masukkan Nama Pembeli : ");
        String cari = input.nextLine().toLowerCase();

        boolean ketemu = false;

        for (Kacamata k : data) {

            if (k.getNamaPembeli().toLowerCase().contains(cari)) {

                System.out.println("-----------------------------");
                System.out.println("ID            : " + k.getId());
                System.out.println("Nama          : " + k.getNamaPembeli());
                System.out.println("Produk        : " + k.getJenisFrame());
                System.out.println("Minus         : " + k.getMinus());
                System.out.println("Jumlah        : " + k.getJumlah());
                System.out.println("Total Harga   : Rp " + k.getTotalHarga());

                ketemu = true;
            }
        }

        if (!ketemu) {
            System.out.println("Data tidak ditemukan.");
        }
    }

    // ================= CARI ID =================
    static Kacamata cariById(int id) {

        for (Kacamata k : data) {
            if (k.getId() == id) {
                return k;
            }
        }

        return null;
    }

    // ================= SIMPAN FILE =================
    static void simpanData() {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Kacamata k : data) {

                pw.println(
                        k.getId() + ";"
                        + k.getNamaPembeli() + ";"
                        + k.getJenisFrame() + ";"
                        + k.getMinus() + ";"
                        + k.getJumlah() + ";"
                        + k.getTotalHarga()
                );
            }

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data.");
        }
    }

    // ================= MUAT FILE =================
    static void muatData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String baris;
            int maxId = 0;

            while ((baris = br.readLine()) != null) {

                String[] b = baris.split(";");

                int id = Integer.parseInt(b[0]);
                String nama = b[1];
                String frame = b[2];
                double minus = Double.parseDouble(b[3]);
                int jumlah = Integer.parseInt(b[4]);
                double total = Double.parseDouble(b[5]);

                data.add(new Kacamata(id, nama, frame,
                        minus, jumlah, total));

                if (id > maxId)
                    maxId = id;
            }

            idBerikutnya = maxId + 1;

            System.out.println("Data berhasil dimuat.");

        } catch (Exception e) {
            System.out.println("Gagal membaca file.");
        }
    }

    // ================= INPUT ANGKA =================
    static int inputInt(String pesan) {

        while (true) {
            try {
                System.out.print(pesan);
                return Integer.parseInt(input.nextLine());

            } catch (Exception e) {
                System.out.println("Masukkan harus berupa angka!");
            }
        }
    }
}
