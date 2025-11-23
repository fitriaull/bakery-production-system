/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokoroti;

import java.util.ArrayList;
import java.util.Scanner;


// Class Penjualan: Mengelola relasi composition dengan ProdukRoti (Penjualan berisi beberapa ProdukRoti)
public class Penjualan {
    // Atribut: List untuk menyimpan produk roti (composition)
    private ArrayList<ProdukRoti> daftarProduk;
    private double totalPenjualan;

    // Constructor
    public Penjualan() {
        this.daftarProduk = new ArrayList<>();
        this.totalPenjualan = 0.0;
    }

    // Method untuk menambah produk (composition: objek Penjualan menciptakan/mengelola ProdukRoti)
    public void tambahProduk(ProdukRoti produk) {
        daftarProduk.add(produk);
        totalPenjualan += produk.getHarga() * produk.getStok(); // Contoh update total
    }

    // Method untuk menampilkan semua produk
    public void tampilkanPenjualan() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Tidak ada data roti.");
            return;
        }
        System.out.println("Daftar Roti:");
        for (ProdukRoti produk : daftarProduk) {
            if (produk instanceof RotiTawar) {
                ((RotiTawar) produk).infoRotiTawar();
            } else if (produk instanceof RotiManis) {
                ((RotiManis) produk).infoRotiManis();
            }
            System.out.println("---");
        }
        System.out.println("Total Penjualan: " + totalPenjualan);
    }

    // Method untuk mencari produk berdasarkan nama
    public void cariProduk(String nama) {
        for (ProdukRoti produk : daftarProduk) {
            if (produk.getNama().equalsIgnoreCase(nama)) {
                if (produk instanceof RotiTawar) {
                    ((RotiTawar) produk).infoRotiTawar();
                } else if (produk instanceof RotiManis) {
                    ((RotiManis) produk).infoRotiManis();
                }
                return;
            }
        }
        System.out.println("Roti dengan nama " + nama + " tidak ditemukan.");
    }

    // Method untuk mengubah produk
    public void ubahProduk(String nama, Scanner scanner) {
        for (ProdukRoti produk : daftarProduk) {
            if (produk.getNama().equalsIgnoreCase(nama)) {
                System.out.print("Harga baru: ");
                double hargaBaru = scanner.nextDouble();
                System.out.print("Stok baru: ");
                int stokBaru = scanner.nextInt();
                scanner.nextLine(); // Konsumsi newline
                produk.setHarga(hargaBaru);
                produk.setStok(stokBaru);
                if (produk instanceof RotiTawar) {
                    System.out.print("Jenis tepung baru: ");
                    String jenisTepungBaru = scanner.nextLine();
                    ((RotiTawar) produk).setJenisTepung(jenisTepungBaru);
                    System.out.print("Ukuran baru: ");
                    String ukuranBaru = scanner.nextLine();
                    ((RotiTawar) produk).setUkuran(ukuranBaru);
                } else if (produk instanceof RotiManis) {
                    System.out.print("Rasa baru: ");
                    String rasaBaru = scanner.nextLine();
                    ((RotiManis) produk).setRasa(rasaBaru);
                    System.out.print("Topping baru: ");
                    String toppingBaru = scanner.nextLine();
                    ((RotiManis) produk).setTopping(toppingBaru);
                }
                System.out.println("Data roti berhasil diubah!");
                return;
            }
        }
        System.out.println("Roti dengan nama " + nama + " tidak ditemukan.");
    }

    // Method untuk cek status produk (misal cek stok)
    public void cekStatusProduk(String nama) {
        for (ProdukRoti produk : daftarProduk) {
            if (produk.getNama().equalsIgnoreCase(nama)) {
                System.out.println("Status Stok: " + (produk.cekKetersediaan(1) ? "Tersedia" : "Tidak Tersedia"));
                return;
            }
        }
        System.out.println("Roti dengan nama " + nama + " tidak ditemukan.");
    }
}