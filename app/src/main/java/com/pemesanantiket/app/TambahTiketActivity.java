package com.pemesanantiket.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.pemesanantiket.app.database.DatabaseHelper;
import com.pemesanantiket.app.model.Tiket;

/**
 * TambahTiketActivity - Activity untuk CREATE tiket baru
 * Menggunakan ENCAPSULATION dengan private fields dan methods
 */
public class TambahTiketActivity extends AppCompatActivity {
    
    // Private fields - ENCAPSULATION
    private TextInputEditText editTextNamaPemesan;
    private Spinner spinnerJenisTiket;
    private TextInputEditText editTextJumlahTiket;
    private TextInputEditText editTextTanggal;
    private TextInputEditText editTextHarga;
    private Button buttonSimpan;
    private Button buttonBatal;
    private DatabaseHelper databaseHelper;
    
    /**
     * Method yang dipanggil saat activity dibuat
     * @param savedInstanceState Bundle untuk menyimpan state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_tiket);
        
        // Set title activity
        getSupportActionBar().setTitle(R.string.tambah_tiket);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        // Inisialisasi komponen
        initViews();
        
        // Inisialisasi database helper
        databaseHelper = new DatabaseHelper(this);
        
        // Setup listener untuk button
        setupButtonListeners();
    }
    
    /**
     * Method untuk inisialisasi komponen View
     * ENCAPSULATION - method private
     */
    private void initViews() {
        editTextNamaPemesan = findViewById(R.id.editTextNamaPemesan);
        spinnerJenisTiket = findViewById(R.id.spinnerJenisTiket);
        editTextJumlahTiket = findViewById(R.id.editTextJumlahTiket);
        editTextTanggal = findViewById(R.id.editTextTanggal);
        editTextHarga = findViewById(R.id.editTextHarga);
        buttonSimpan = findViewById(R.id.buttonSimpan);
        buttonBatal = findViewById(R.id.buttonBatal);
    }
    
    /**
     * Method untuk setup listener button
     * ENCAPSULATION - method private
     */
    private void setupButtonListeners() {
        // Listener untuk button Simpan
        buttonSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanTiket();
            }
        });
        
        // Listener untuk button Batal
        buttonBatal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    
    /**
     * Method untuk menyimpan tiket baru ke database
     * ENCAPSULATION - method private
     */
    private void simpanTiket() {
        // Validasi input
        if (!validasiInput()) {
            return;
        }
        
        try {
            // Ambil data dari form
            String namaPemesan = editTextNamaPemesan.getText().toString().trim();
            String jenisTiket = spinnerJenisTiket.getSelectedItem().toString();
            int jumlahTiket = Integer.parseInt(editTextJumlahTiket.getText().toString());
            String tanggal = editTextTanggal.getText().toString().trim();
            double harga = Double.parseDouble(editTextHarga.getText().toString());
            
            // Buat objek Tiket baru
            // Menggunakan INHERITANCE - Tiket extends Entity
            Tiket tiket = new Tiket(namaPemesan, jenisTiket, jumlahTiket, tanggal, harga);
            
            // Simpan ke database (CREATE operation)
            long id = databaseHelper.tambahTiket(tiket);
            
            if (id > 0) {
                // Berhasil menyimpan
                Toast.makeText(this, "Tiket berhasil ditambahkan!", Toast.LENGTH_SHORT).show();
                finish(); // Tutup activity dan kembali ke MainActivity
            } else {
                // Gagal menyimpan
                Toast.makeText(this, "Gagal menambahkan tiket!", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Format angka tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Method untuk validasi input form
     * ENCAPSULATION - method private
     * @return true jika semua input valid
     */
    private boolean validasiInput() {
        if (editTextNamaPemesan.getText().toString().trim().isEmpty()) {
            editTextNamaPemesan.setError("Nama pemesan harus diisi!");
            return false;
        }
        
        if (editTextJumlahTiket.getText().toString().trim().isEmpty()) {
            editTextJumlahTiket.setError("Jumlah tiket harus diisi!");
            return false;
        }
        
        if (editTextTanggal.getText().toString().trim().isEmpty()) {
            editTextTanggal.setError("Tanggal keberangkatan harus diisi!");
            return false;
        }
        
        if (editTextHarga.getText().toString().trim().isEmpty()) {
            editTextHarga.setError("Harga harus diisi!");
            return false;
        }
        
        return true;
    }
    
    /**
     * Method untuk handle tombol back di action bar
     * @return true jika event sudah ditangani
     */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
