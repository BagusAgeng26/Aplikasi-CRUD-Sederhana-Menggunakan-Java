package com.example.aplikasicrud;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etId, etTitle, etIsbn, etPublisher;
    Button btnSave, btnUpdate, btnDelete, btnShow;
    TextView tvResult;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi database dan view
        db = new DatabaseHelper(this);

        etId = findViewById(R.id.etId);
        etTitle = findViewById(R.id.etTitle);
        etIsbn = findViewById(R.id.etIsbn);
        etPublisher = findViewById(R.id.etPublisher);

        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnShow = findViewById(R.id.btnShow);

        tvResult = findViewById(R.id.tvResult);

        // Tombol Simpan
        btnSave.setOnClickListener(view -> {
            db.insertBook(
                    etTitle.getText().toString(),
                    etIsbn.getText().toString(),
                    etPublisher.getText().toString()
            );
            Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
            clearFields();
        });

        // Tombol Update
        btnUpdate.setOnClickListener(view -> {
            String idStr = etId.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Masukkan ID untuk update", Toast.LENGTH_SHORT).show();
                return;
            }

            db.updateBook(
                    Integer.parseInt(idStr),
                    etTitle.getText().toString(),
                    etIsbn.getText().toString(),
                    etPublisher.getText().toString()
            );
            Toast.makeText(this, "Data berhasil diupdate", Toast.LENGTH_SHORT).show();
            clearFields();
        });


        // Tombol Hapus
        btnDelete.setOnClickListener(view -> {
            String idStr = etId.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Masukkan ID untuk hapus", Toast.LENGTH_SHORT).show();
                return;
            }

            db.deleteBook(Integer.parseInt(idStr));
            Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
            clearFields();
        });


        // Tombol Lihat Semua Data
        btnShow.setOnClickListener(view -> {
            ArrayList<String> list = db.getAllBooks();
            StringBuilder sb = new StringBuilder();
            for (String book : list) {
                sb.append(book).append("\n");
            }
            tvResult.setText(sb.toString());
        });
    }

    // Fungsi untuk mengosongkan semua field input
    private void clearFields() {
        etId.setText("");
        etTitle.setText("");
        etIsbn.setText("");
        etPublisher.setText("");
    }
}
