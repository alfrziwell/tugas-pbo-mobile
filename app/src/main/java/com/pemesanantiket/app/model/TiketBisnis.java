package com.pemesanantiket.app.model;

/**
 * Class TiketBisnis yang mewarisi dari Tiket
 * Menunjukkan INHERITANCE (Pilar OOP ke-2) dan POLYMORPHISM (Pilar OOP ke-3)
 * 
 * Class ini adalah contoh konkret dari konsep INHERITANCE
 * dimana TiketBisnis mewarisi semua property dan method dari Tiket
 */
public class TiketBisnis extends Tiket {
    
    // Private field tambahan - ENCAPSULATION
    private boolean fasilitasLounge;
    
    /**
     * Constructor untuk TiketBisnis
     */
    public TiketBisnis(int id, String namaPemesan, int jumlahTiket, 
                       String tanggalKeberangkatan, double harga, boolean fasilitasLounge) {
        super(id, namaPemesan, "Bisnis", jumlahTiket, tanggalKeberangkatan, harga);
        this.fasilitasLounge = fasilitasLounge;
    }
    
    /**
     * Getter untuk fasilitas lounge
     * @return true jika ada fasilitas lounge
     */
    public boolean isFasilitasLounge() {
        return fasilitasLounge;
    }
    
    /**
     * Setter untuk fasilitas lounge
     * @param fasilitasLounge status fasilitas lounge
     */
    public void setFasilitasLounge(boolean fasilitasLounge) {
        this.fasilitasLounge = fasilitasLounge;
    }
    
    /**
     * Override method dari parent class
     * Menunjukkan POLYMORPHISM (Pilar OOP ke-3)
     * @return String representasi khusus untuk tiket bisnis
     */
    @Override
    public String getDisplayText() {
        String baseText = super.getDisplayText();
        return baseText + " [Bisnis" + (fasilitasLounge ? " + Lounge" : "") + "]";
    }
    
    /**
     * Override method hitungTotalHarga dengan tambahan biaya lounge
     * Menunjukkan POLYMORPHISM
     * @return Total harga dengan biaya tambahan
     */
    @Override
    public double hitungTotalHarga() {
        double baseHarga = super.hitungTotalHarga();
        if (fasilitasLounge) {
            return baseHarga + (50000 * getJumlahTiket()); // Tambahan 50rb per tiket untuk lounge
        }
        return baseHarga;
    }
}
