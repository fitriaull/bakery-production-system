/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokoroti;

// Subclass RotiTawar: Mewarisi ProdukRoti
public class RotiTawar extends ProdukRoti {
    // Atribut private tambahan
    private String jenisTepung;
    private String ukuran;

    // Constructor berparameter, memanggil super
    public RotiTawar(String nama, double harga, int stok, String jenisTepung, String ukuran) {
        super(nama, harga, stok);
        this.jenisTepung = jenisTepung;
        this.ukuran = ukuran;
    }

    // Getter dan Setter
    public String getJenisTepung() {
        return jenisTepung;
    }

    public void setJenisTepung(String jenisTepung) {
        this.jenisTepung = jenisTepung;
    }

    public String getUkuran() {
        return ukuran;
    }

    public void setUkuran(String ukuran) {
        this.ukuran = ukuran;
    }

    // Method tambahan 1: Info spesifik Roti Tawar
    public void infoRotiTawar() {
        tampilkanInfo();
        System.out.println("Jenis Tepung: " + jenisTepung + ", Ukuran: " + ukuran);
    }

    // Method tambahan 2: Hitung diskon (contoh sederhana)
    public double hitungDiskon(int jumlah) {
        double total = hitungTotalHarga(jumlah);
        return total * 0.1; // Diskon 10%
    }
}