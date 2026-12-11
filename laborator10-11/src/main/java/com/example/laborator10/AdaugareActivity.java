package com.example.laborator10;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.io.FileOutputStream;

public class AdaugareActivity extends AppCompatActivity {

    private EditText etModel;
    private EditText etMarime;
    private EditText etCuloare;
    private EditText etPret;
    private long adidasId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adaugare);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etModel = findViewById(R.id.etModel);
        etMarime = findViewById(R.id.etMarime);
        etCuloare = findViewById(R.id.etCuloare);
        etPret = findViewById(R.id.etPret);

        Button btnSalveazaInBd = findViewById(R.id.btnSalveazaInBd);

        if (getIntent().hasExtra("adidas_id")) {
            adidasId = getIntent().getLongExtra("adidas_id", -1);
            etModel.setText(getIntent().getStringExtra("adidas_model"));
            etMarime.setText(String.valueOf(getIntent().getIntExtra("adidas_marime", 0)));
            etCuloare.setText(getIntent().getStringExtra("adidas_culoare"));
            etPret.setText(String.valueOf(getIntent().getDoubleExtra("adidas_pret", 0.0)));
            btnSalveazaInBd.setText("Modificați adidas");
        }

        btnSalveazaInBd.setOnClickListener(v -> {
            String modelStr = etModel.getText().toString().trim();
            String marimeStr = etMarime.getText().toString().trim();
            String culoareStr = etCuloare.getText().toString().trim();
            String pretStr = etPret.getText().toString().trim();

            if (modelStr.isEmpty() || marimeStr.isEmpty() || pretStr.isEmpty()) {
                Toast.makeText(this, "Completați toate câmpurile!", Toast.LENGTH_SHORT).show();
                return;
            }

            int marime = Integer.parseInt(marimeStr);
            double pret = Double.parseDouble(pretStr);

            AdidasDatabase db = Room.databaseBuilder(getApplicationContext(), AdidasDatabase.class, "adidas_db")
                    .allowMainThreadQueries()
                    .build();

            if (adidasId != -1) {
                Adidas adidas = new Adidas(adidasId, modelStr, marime, culoareStr, pret);
                db.getAdidasDAO().update(adidas);
                Toast.makeText(this, "Modificat în baza de date!", Toast.LENGTH_SHORT).show();
            } else {
                Adidas adidas = new Adidas(0, modelStr, marime, culoareStr, pret);
                db.getAdidasDAO().insert(adidas);
                salveazaInFisierText(modelStr, marimeStr, culoareStr, pretStr);
                Toast.makeText(this, "Salvat în baza de date și fișier text!", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }

    private void salveazaInFisierText(String model, String marime, String culoare, String pret) {
        try {
            FileOutputStream fos = openFileOutput("adidasi.txt", MODE_APPEND);
            String linie = "Model: " + model + " | Mărime: " + marime + " | Culoare: " + culoare + " | Preț: " + pret + " RON\n";
            fos.write(linie.getBytes());
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}