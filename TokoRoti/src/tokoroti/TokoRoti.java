/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tokoroti;  // Tambahkan package sesuai NetBeans

import java.util.Scanner;  // Import di atas class, bukan di dalam method

// Class TokoRoti: Kelas utama untuk menjalankan program dan menampilkan menu 
public class TokoRoti {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Penjualan penjualan = new Penjualan(); // Objek Penjualan untuk mengelola data roti dan transaksi

        while (true) {
            // Menampilkan menu utama
            System.out.println("\n=== Aplikasi Produksi Toko Roti ===");
            System.out.println("1. Tambah Data Roti");
            System.out.println("2. Tampilkan Data Roti");
            System.out.println("3. Cari Data Roti");
            System.out.println("4. Ubah Data Roti");
            System.out.println("5. Cek Status Data Roti");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (pilihan) {
                case 1:
                    // Tambah data roti
                    System.out.print("Jenis roti (Tawar/Manis): ");
                    String jenis = scanner.nextLine();
                    System.out.print("Nama roti: ");
                    String nama = scanner.nextLine();
                    System.out.print("Harga: ");
                    double harga = scanner.nextDouble();
                    System.out.print("Stok: ");
                    int stok = scanner.nextInt();
                    scanner.nextLine(); // Konsumsi newline

                    if (jenis.equalsIgnoreCase("Tawar")) {
                        System.out.print("Jenis tepung: ");
                        String jenisTepung = scanner.nextLine();
                        System.out.print("Ukuran: ");
                        String ukuran = scanner.nextLine();
                        RotiTawar rotiTawar = new RotiTawar(nama, harga, stok, jenisTepung, ukuran);
                        penjualan.tambahProduk(rotiTawar);
                        System.out.println("Roti Tawar berhasil ditambahkan!");
                    } else if (jenis.equalsIgnoreCase("Manis")) {
                        System.out.print("Rasa: ");
                        String rasa = scanner.nextLine();
                        System.out.print("Topping: ");
                        String topping = scanner.nextLine();
                        RotiManis rotiManis = new RotiManis(nama, harga, stok, rasa, topping);
                        penjualan.tambahProduk(rotiManis);
                        System.out.println("Roti Manis berhasil ditambahkan!");
                    } else {
                        System.out.println("Jenis roti tidak valid!");
                    }
                    break;
                case 2:
                    // Tampilkan data roti
                    penjualan.tampilkanPenjualan();
                    break;
                case 3:
                    // Cari data roti berdasarkan nama
                    System.out.print("Masukkan nama roti yang dicari: ");
                    String cariNama = scanner.nextLine();
                    penjualan.cariProduk(cariNama);
                    break;
                case 4:
                    // Ubah data roti
                    System.out.print("Masukkan nama roti yang ingin diubah: ");
                    String ubahNama = scanner.nextLine();
                    penjualan.ubahProduk(ubahNama, scanner);
                    break;
                case 5:
                    // Cek status data roti (misal cek stok)
                    System.out.print("Masukkan nama roti untuk cek status: ");
                    String statusNama = scanner.nextLine();
                    penjualan.cekStatusProduk(statusNama);
                    break;
                case 6:
                    // Keluar dari program
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }  // Pastikan kurung kurawal ini menutup method main dan class
}