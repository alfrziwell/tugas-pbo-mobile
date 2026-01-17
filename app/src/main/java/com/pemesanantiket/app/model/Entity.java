package com.pemesanantiket.app.model;

/**
 * Abstract class untuk menunjukkan konsep ABSTRACTION (Pilar OOP ke-4)
 * Class ini menjadi base class untuk semua entity dalam aplikasi
 */
public abstract class Entity {
    // Protected field untuk menunjukkan ENCAPSULATION (Pilar OOP ke-1)
    protected int id;
    
    /**
     * Constructor untuk inisialisasi entity
     * @param id ID dari entity
     */
    public Entity(int id) {
        this.id = id;
    }
    
    /**
     * Getter untuk ID - ENCAPSULATION
     * @return ID entity
     */
    public int getId() {
        return id;
    }
    
    /**
     * Setter untuk ID - ENCAPSULATION
     * @param id ID baru
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Abstract method yang harus diimplementasikan oleh subclass
     * Menunjukkan POLYMORPHISM (Pilar OOP ke-3)
     * @return String representasi dari entity
     */
    public abstract String getDisplayText();
}
