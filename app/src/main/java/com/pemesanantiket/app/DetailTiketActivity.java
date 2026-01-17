package com.pemesanantiket.app;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.pemesanantiket.app.database.DatabaseHelper;
import com.pemesanantiket.app.model.Tiket;

/**
 * DetailTiketActivity - Activity untuk READ, UPDATE, dan DELETE tiket
 * Menggunakan ENCAPSULATION dengan private fields dan methods
 */
public class DetailTiketActivity extends AppCompatActivity {
    
    // Private fields - ENCAPSULATION
    private TextInputEditText editTextNamaPemesan;
    private Spinner spinnerJenisTiket;
    private TextInputEditText editTextJumlahTiket;
    private TextInputEditText editTextTanggal;
    private TextInputEditText editTextHarga;
    private Button buttonUpdate;
    private Button buttonHapus;
    private DatabaseHelper databaseHelper;
    private Tiket tiket;
    private int tiketId;
    
    /**
     * Method yang dipanggil saat activity dibuat
     * @param savedInstanceState Bundle untuk menyimpan state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_tiket);
        
        // Set title activity
        getSupportActionBar().setTitle(R.string.detail_tiket);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        
        // Ambil ID tiket dari intent
        tiketId = getIntent().getIntExtra("TIKET_ID", -1);
        
        // Inisialisasi komponen
        initViews();
        
        // Inisialisasi database helper
        databaseHelper = new DatabaseHelper(this);
        
        // Load data tiket (READ operation)
        loadDataTiket();
        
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
        buttonUpdate = findViewById(R.id.buttonUpdate);
        buttonHapus = findViewById(R.id.buttonHapus);
    }
    
    /**
     * Method untuk memuat data tiket dari database (READ operation)
     * ENCAPSULATION - method private
     */
    private void loadDataTiket() {
        if (tiketId == -1) {
            Toast.makeText(this, "ID tiket tidak valid!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        // Ambil tiket dari database
        tiket = databaseHelper.getTiketById(tiketId);
        
        if (tiket == null) {
            Toast.makeText(this, "Tiket tidak ditemukan!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        // Tampilkan data di form
        editTextNamaPemesan.setText(tiket.getNamaPemesan());
        
        // Set spinner sesuai jenis tiket
        String[] jenisTiketArray = getResources().getStringArray(R.array.jenis_tiket_array);
        for (int i = 0; i < jenisTiketArray.length; i++) {
            if (jenisTiketArray[i].equals(tiket.getJenisTiket())) {
                spinnerJenisTiket.setSelection(i);
                break;
            }
        }
        
        editTextJumlahTiket.setText(String.valueOf(tiket.getJumlahTiket()));
        editTextTanggal.setText(tiket.getTanggalKeberangkatan());
        editTextHarga.setText(String.valueOf(tiket.getHarga()));
    }
    
    /**
     * Method untuk setup listener button
     * ENCAPSULATION - method private
     */
    private void setupButtonListeners() {
        // Listener untuk button Update
        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateTiket();
            }
        });
        
        // Listener untuk button Hapus
        buttonHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                konfirmasiHapus();
            }
        });
    }
    
    /**
     * Method untuk update tiket (UPDATE operation)
     * ENCAPSULATION - method private
     */
    private void updateTiket() {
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
            
            // Update data tiket menggunakan setter (ENCAPSULATION)
            tiket.setNamaPemesan(namaPemesan);
            tiket.setJenisTiket(jenisTiket);
            tiket.setJumlahTiket(jumlahTiket);
            tiket.setTanggalKeberangkatan(tanggal);
            tiket.setHarga(harga);
            
            // Update ke database
            int rowsAffected = databaseHelper.updateTiket(tiket);
            
            if (rowsAffected > 0) {
                // Berhasil update
                Toast.makeText(this, "Tiket berhasil diupdate!", Toast.LENGTH_SHORT).show();
                finish(); // Tutup activity dan kembali ke MainActivity
            } else {
                // Gagal update
                Toast.makeText(this, "Gagal mengupdate tiket!", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Format angka tidak valid!", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Method untuk konfirmasi sebelum menghapus tiket
     * ENCAPSULATION - method private
     */
    private void konfirmasiHapus() {
        // Buat AlertDialog untuk konfirmasi
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage("Apakah Anda yakin ingin menghapus tiket ini?")
                .setPositiveButton("Ya", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        hapusTiket();
                    }
                })
                .setNegativeButton("Tidak", null)
                .show();
    }
    
    /**
     * Method untuk menghapus tiket (DELETE operation)
     * ENCAPSULATION - method private
     */
    private void hapusTiket() {
        // Hapus dari database
        int rowsAffected = databaseHelper.hapusTiket(tiketId);
        
        if (rowsAffected > 0) {
            // Berhasil menghapus
            Toast.makeText(this, "Tiket berhasil dihapus!", Toast.LENGTH_SHORT).show();
            finish(); // Tutup activity dan kembali ke MainActivity
        } else {
            // Gagal menghapus
            Toast.makeText(this, "Gagal menghapus tiket!", Toast.LENGTH_SHORT).show();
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
