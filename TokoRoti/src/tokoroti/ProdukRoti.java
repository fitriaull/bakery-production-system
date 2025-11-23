/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokoroti;

// Superclass ProdukRoti: Mewakili produk roti umum
public class ProdukRoti {
    // Atribut private untuk encapsulation
    private String nama;
    private double harga;
    private int stok;

    // Constructor default
    public ProdukRoti() {
        this.nama = "";
        this.harga = 0.0;
        this.stok = 0;
    }

    // Constructor berparameter (minimal 1)
    public ProdukRoti(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter dan Setter untuk encapsulation
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Method tambahan 1: Hitung total harga berdasarkan jumlah
    public double hitungTotalHarga(int jumlah) {
        return harga * jumlah;
    }

    // Method tambahan 2: Cek ketersediaan stok
    public boolean cekKetersediaan(int jumlah) {
        return stok >= jumlah;
    }

    // Method untuk menampilkan info dasar
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + ", Harga: " + harga + ", Stok: " + stok);
    }
}