package com.pemesanantiket.app.model;

/**
 * Class Tiket yang mewarisi dari Entity
 * Menunjukkan INHERITANCE (Pilar OOP ke-2)
 * 
 * Class ini juga menunjukkan ENCAPSULATION dengan menggunakan
 * private fields dan public getter/setter
 */
public class Tiket extends Entity {
    
    // Private fields - ENCAPSULATION (Pilar OOP ke-1)
    private String namaPemesan;
    private String jenisTiket;
    private int jumlahTiket;
    private String tanggalKeberangkatan;
    private double harga;
    
    /**
     * Constructor untuk membuat objek Tiket baru
     * @param id ID tiket
     * @param namaPemesan Nama pemesan
     * @param jenisTiket Jenis tiket (Ekonomi, Bisnis, First Class)
     * @param jumlahTiket Jumlah tiket yang dipesan
     * @param tanggalKeberangkatan Tanggal keberangkatan
     * @param harga Harga total
     */
    public Tiket(int id, String namaPemesan, String jenisTiket, 
                  int jumlahTiket, String tanggalKeberangkatan, double harga) {
        super(id); // Memanggil constructor parent class - INHERITANCE
        this.namaPemesan = namaPemesan;
        this.jenisTiket = jenisTiket;
        this.jumlahTiket = jumlahTiket;
        this.tanggalKeberangkatan = tanggalKeberangkatan;
        this.harga = harga;
    }
    
    /**
     * Constructor tanpa ID (untuk insert ke database)
     */
    public Tiket(String namaPemesan, String jenisTiket, 
                  int jumlahTiket, String tanggalKeberangkatan, double harga) {
        super(0); // ID akan di-generate oleh database
        this.namaPemesan = namaPemesan;
        this.jenisTiket = jenisTiket;
        this.jumlahTiket = jumlahTiket;
        this.tanggalKeberangkatan = tanggalKeberangkatan;
        this.harga = harga;
    }
    
    // Getter methods - ENCAPSULATION
    public String getNamaPemesan() {
        return namaPemesan;
    }
    
    public String getJenisTiket() {
        return jenisTiket;
    }
    
    public int getJumlahTiket() {
        return jumlahTiket;
    }
    
    public String getTanggalKeberangkatan() {
        return tanggalKeberangkatan;
    }
    
    public double getHarga() {
        return harga;
    }
    
    // Setter methods - ENCAPSULATION
    public void setNamaPemesan(String namaPemesan) {
        this.namaPemesan = namaPemesan;
    }
    
    public void setJenisTiket(String jenisTiket) {
        this.jenisTiket = jenisTiket;
    }
    
    public void setJumlahTiket(int jumlahTiket) {
        this.jumlahTiket = jumlahTiket;
    }
    
    public void setTanggalKeberangkatan(String tanggalKeberangkatan) {
        this.tanggalKeberangkatan = tanggalKeberangkatan;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    /**
     * Implementasi abstract method dari parent class
     * Menunjukkan POLYMORPHISM (Pilar OOP ke-3)
     * @return String representasi tiket
     */
    @Override
    public String getDisplayText() {
        return namaPemesan + " - " + jenisTiket + " (" + jumlahTiket + " tiket)";
    }
    
    /**
     * Method untuk menghitung total harga
     * @return Total harga setelah kalkulasi
     */
    public double hitungTotalHarga() {
        return harga * jumlahTiket;
    }
}
