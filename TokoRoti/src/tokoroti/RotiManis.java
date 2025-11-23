/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokoroti;



// Subclass RotiManis: Mewarisi ProdukRoti
public class RotiManis extends ProdukRoti {
    // Atribut private tambahan
    private String rasa;
    private String topping;

    // Constructor berparameter, memanggil super
    public RotiManis(String nama, double harga, int stok, String rasa, String topping) {
        super(nama, harga, stok);
        this.rasa = rasa;
        this.topping = topping;
    }

    // Getter dan Setter
    public String getRasa() {
        return rasa;
    }

    public void setRasa(String rasa) {
        this.rasa = rasa;
    }

    public String getTopping() {
        return topping;
    }

    public void setTopping(String topping) {
        this.topping = topping;
    }

    // Method tambahan 1: Info spesifik Roti Manis
    public void infoRotiManis() {
        tampilkanInfo();
        System.out.println("Rasa: " + rasa + ", Topping: " + topping);
    }

    // Method tambahan 2: Hitung harga tambahan (contoh sederhana)
    public double hitungHargaTambahan() {
        return getHarga() + 5000; // Tambahan harga untuk topping
    }
}