package com.pemesanantiket.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pemesanantiket.app.database.DatabaseHelper;
import com.pemesanantiket.app.model.Tiket;

import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity - Activity utama untuk menampilkan daftar tiket
 * Menggunakan ENCAPSULATION dengan private fields dan methods
 */
public class MainActivity extends AppCompatActivity {
    
    // Private fields - ENCAPSULATION
    private ListView listViewTiket;
    private FloatingActionButton fabTambah;
    private DatabaseHelper databaseHelper;
    private List<Tiket> listTiket;
    private ArrayAdapter<String> adapter;
    
    /**
     * Method yang dipanggil saat activity dibuat
     * @param savedInstanceState Bundle untuk menyimpan state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Inisialisasi komponen UI
        initViews();
        
        // Inisialisasi database helper
        databaseHelper = new DatabaseHelper(this);
        
        // Setup listener untuk FAB
        setupFabListener();
        
        // Setup listener untuk ListView
        setupListViewListener();
    }
    
    /**
     * Method untuk inisialisasi komponen View
     * ENCAPSULATION - method private
     */
    private void initViews() {
        listViewTiket = findViewById(R.id.listViewTiket);
        fabTambah = findViewById(R.id.fabTambah);
    }
    
    /**
     * Method untuk setup listener FloatingActionButton
     * ENCAPSULATION - method private
     */
    private void setupFabListener() {
        fabTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent untuk membuka TambahTiketActivity
                Intent intent = new Intent(MainActivity.this, TambahTiketActivity.class);
                startActivity(intent);
            }
        });
    }
    
    /**
     * Method untuk setup listener ListView
     * ENCAPSULATION - method private
     */
    private void setupListViewListener() {
        listViewTiket.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Ambil tiket yang diklik
                Tiket tiket = listTiket.get(position);
                
                // Intent untuk membuka DetailTiketActivity
                Intent intent = new Intent(MainActivity.this, DetailTiketActivity.class);
                intent.putExtra("TIKET_ID", tiket.getId());
                startActivity(intent);
            }
        });
    }
    
    /**
     * Method yang dipanggil saat activity kembali ke foreground
     * Digunakan untuk refresh data setelah menambah/edit/hapus
     */
    @Override
    protected void onResume() {
        super.onResume();
        // Load data dari database
        loadDataTiket();
    }
    
    /**
     * Method untuk memuat data tiket dari database dan menampilkannya
     * ENCAPSULATION - method private
     */
    private void loadDataTiket() {
        // Ambil semua tiket dari database
        listTiket = databaseHelper.getAllTiket();
        
        // Buat list string untuk ditampilkan di ListView
        List<String> listString = new ArrayList<>();
        
        if (listTiket.isEmpty()) {
            // Jika tidak ada data, tampilkan pesan
            listString.add(getString(R.string.belum_ada_data));
        } else {
            // Loop melalui list tiket dan tambahkan ke list string
            // Menggunakan POLYMORPHISM - method getDisplayText() dari Entity
            for (Tiket tiket : listTiket) {
                listString.add(tiket.getDisplayText());
            }
        }
        
        // Buat adapter dan set ke ListView
        adapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_list_item_1, 
                listString);
        listViewTiket.setAdapter(adapter);
    }
}
