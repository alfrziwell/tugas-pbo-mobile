package com.pemesanantiket.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.pemesanantiket.app.model.Tiket;

import java.util.ArrayList;
import java.util.List;

/**
 * Class DatabaseHelper untuk mengelola koneksi dan operasi database SQLite
 * Menggunakan ENCAPSULATION dengan private database instance
 */
public class DatabaseHelper extends SQLiteOpenHelper {
    
    // Konstanta untuk database
    private static final String DATABASE_NAME = "pemesanan_tiket.db";
    private static final int DATABASE_VERSION = 1;
    
    // Nama tabel dan kolom
    private static final String TABLE_TIKET = "tiket";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAMA_PEMESAN = "nama_pemesan";
    private static final String COLUMN_JENIS_TIKET = "jenis_tiket";
    private static final String COLUMN_JUMLAH_TIKET = "jumlah_tiket";
    private static final String COLUMN_TANGGAL_KEBERANGKATAN = "tanggal_keberangkatan";
    private static final String COLUMN_HARGA = "harga";
    
    /**
     * Constructor untuk DatabaseHelper
     * @param context Context aplikasi
     */
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    /**
     * Method yang dipanggil saat database pertama kali dibuat
     * @param db SQLiteDatabase instance
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Query untuk membuat tabel tiket
        String createTableQuery = "CREATE TABLE " + TABLE_TIKET + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAMA_PEMESAN + " TEXT NOT NULL, " +
                COLUMN_JENIS_TIKET + " TEXT NOT NULL, " +
                COLUMN_JUMLAH_TIKET + " INTEGER NOT NULL, " +
                COLUMN_TANGGAL_KEBERANGKATAN + " TEXT NOT NULL, " +
                COLUMN_HARGA + " REAL NOT NULL" +
                ")";
        db.execSQL(createTableQuery);
    }
    
    /**
     * Method yang dipanggil saat database perlu di-upgrade
     * @param db SQLiteDatabase instance
     * @param oldVersion Versi database lama
     * @param newVersion Versi database baru
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop tabel lama jika ada
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TIKET);
        // Buat tabel baru
        onCreate(db);
    }
    
    /**
     * Method untuk CREATE - Menambahkan tiket baru ke database
     * @param tiket Objek Tiket yang akan disimpan
     * @return ID dari tiket yang baru saja ditambahkan
     */
    public long tambahTiket(Tiket tiket) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        // Memasukkan data ke ContentValues
        values.put(COLUMN_NAMA_PEMESAN, tiket.getNamaPemesan());
        values.put(COLUMN_JENIS_TIKET, tiket.getJenisTiket());
        values.put(COLUMN_JUMLAH_TIKET, tiket.getJumlahTiket());
        values.put(COLUMN_TANGGAL_KEBERANGKATAN, tiket.getTanggalKeberangkatan());
        values.put(COLUMN_HARGA, tiket.getHarga());
        
        // Insert data ke database
        long id = db.insert(TABLE_TIKET, null, values);
        db.close();
        return id;
    }
    
    /**
     * Method untuk READ - Mengambil semua tiket dari database
     * @return List berisi semua tiket
     */
    public List<Tiket> getAllTiket() {
        List<Tiket> listTiket = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        // Query untuk mengambil semua data
        String selectQuery = "SELECT * FROM " + TABLE_TIKET + " ORDER BY " + COLUMN_ID + " DESC";
        Cursor cursor = db.rawQuery(selectQuery, null);
        
        // Loop melalui cursor dan tambahkan ke list
        if (cursor.moveToFirst()) {
            do {
                Tiket tiket = new Tiket(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA_PEMESAN)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JENIS_TIKET)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_JUMLAH_TIKET)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TANGGAL_KEBERANGKATAN)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_HARGA))
                );
                listTiket.add(tiket);
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return listTiket;
    }
    
    /**
     * Method untuk READ - Mengambil tiket berdasarkan ID
     * @param id ID tiket yang dicari
     * @return Objek Tiket atau null jika tidak ditemukan
     */
    public Tiket getTiketById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_TIKET, 
                new String[]{COLUMN_ID, COLUMN_NAMA_PEMESAN, COLUMN_JENIS_TIKET, 
                             COLUMN_JUMLAH_TIKET, COLUMN_TANGGAL_KEBERANGKATAN, COLUMN_HARGA},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(id)},
                null, null, null, null);
        
        Tiket tiket = null;
        if (cursor != null && cursor.moveToFirst()) {
            tiket = new Tiket(
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAMA_PEMESAN)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JENIS_TIKET)),
                cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_JUMLAH_TIKET)),
                cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TANGGAL_KEBERANGKATAN)),
                cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_HARGA))
            );
            cursor.close();
        }
        db.close();
        return tiket;
    }
    
    /**
     * Method untuk UPDATE - Mengupdate data tiket
     * @param tiket Objek Tiket yang sudah diupdate
     * @return Jumlah baris yang terpengaruh
     */
    public int updateTiket(Tiket tiket) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        
        // Memasukkan data baru ke ContentValues
        values.put(COLUMN_NAMA_PEMESAN, tiket.getNamaPemesan());
        values.put(COLUMN_JENIS_TIKET, tiket.getJenisTiket());
        values.put(COLUMN_JUMLAH_TIKET, tiket.getJumlahTiket());
        values.put(COLUMN_TANGGAL_KEBERANGKATAN, tiket.getTanggalKeberangkatan());
        values.put(COLUMN_HARGA, tiket.getHarga());
        
        // Update data di database
        int rowsAffected = db.update(TABLE_TIKET, values, COLUMN_ID + "=?",
                new String[]{String.valueOf(tiket.getId())});
        db.close();
        return rowsAffected;
    }
    
    /**
     * Method untuk DELETE - Menghapus tiket dari database
     * @param id ID tiket yang akan dihapus
     * @return Jumlah baris yang terpengaruh
     */
    public int hapusTiket(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_TIKET, COLUMN_ID + "=?",
                new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected;
    }
    
    /**
     * Method untuk menghitung jumlah tiket dalam database
     * @return Jumlah tiket
     */
    public int getJumlahTiket() {
        SQLiteDatabase db = this.getReadableDatabase();
        String countQuery = "SELECT COUNT(*) FROM " + TABLE_TIKET;
        Cursor cursor = db.rawQuery(countQuery, null);
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        db.close();
        return count;
    }
}
