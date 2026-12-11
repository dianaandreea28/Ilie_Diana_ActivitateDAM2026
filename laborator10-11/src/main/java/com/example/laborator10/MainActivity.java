package com.example.laborator10;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.text.DecimalFormat;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private AdidasDatabase bdAdidas;
    private ListView lvAdidasiBd;
    private ArrayAdapter<Adidas> adapter;
    private List<Adidas> listaAdidasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bdAdidas = Room.databaseBuilder(getApplicationContext(), AdidasDatabase.class, "adidas_db")
                .allowMainThreadQueries()
                .build();

        Button button = findViewById(R.id.button);
        Button btnAfiseazaToti = findViewById(R.id.btnAfiseazaToti);
        Button btnCautaModel = findViewById(R.id.btnCautaModel);
        Button btnAfiseazaScumpi = findViewById(R.id.btnAfiseazaScumpi);
        Button btnVizualizareFisierText = findViewById(R.id.btnVizualizareFisierText);
        Button btnAfiseazaFavorite = findViewById(R.id.btnAfiseazaFavorite);
        Button btnDeschideSetari = findViewById(R.id.btnDeschideSetari);
        lvAdidasiBd = findViewById(R.id.lvAdidasiBd);

        button.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugareActivity.class);
            startActivity(intent);
        });

        btnAfiseazaToti.setOnClickListener(v -> {
            incarcaDateDinBd();
            Toast.makeText(this, "Afișare toți adidașii din baza de date", Toast.LENGTH_SHORT).show();
        });

        btnCautaModel.setOnClickListener(v -> {
            List<Adidas> rezultate = bdAdidas.getAdidasDAO().getByModel("tralala");
            if (rezultate.isEmpty()) {
                Toast.makeText(this, "Nu s-au găsit adidași cu modelul tralala", Toast.LENGTH_SHORT).show();
            } else {
                seteazaAdapterCuSetari(rezultate);
                Toast.makeText(this, "Afișare " + rezultate.size() + " rezultate găsite", Toast.LENGTH_SHORT).show();
            }
        });

        btnAfiseazaScumpi.setOnClickListener(v -> {
            List<Adidas> scumpi = bdAdidas.getAdidasDAO().getAdidasiScumpi(500.0);
            if (scumpi.isEmpty()) {
                Toast.makeText(this, "Nu s-au găsit adidași cu prețul peste 500 RON", Toast.LENGTH_SHORT).show();
            } else {
                seteazaAdapterCuSetari(scumpi);
                Toast.makeText(this, "Afișare " + scumpi.size() + " adidași cu prețul peste 500 RON", Toast.LENGTH_SHORT).show();
            }
        });

        btnVizualizareFisierText.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VizualizareFisierActivity.class);
            startActivity(intent);
        });

        btnAfiseazaFavorite.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
            startActivity(intent);
        });

        btnDeschideSetari.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SetariActivity.class);
            startActivity(intent);
        });

        lvAdidasiBd.setOnItemClickListener((parent, view, position, id) -> {
            if (listaAdidasi != null && position < listaAdidasi.size()) {
                Adidas adidas = listaAdidasi.get(position);
                Intent intent = new Intent(MainActivity.this, AdaugareActivity.class);
                intent.putExtra("adidas_id", adidas.getId());
                intent.putExtra("adidas_model", adidas.getModel());
                intent.putExtra("adidas_marime", adidas.getMarime());
                intent.putExtra("adidas_culoare", adidas.getCuloare());
                intent.putExtra("adidas_pret", adidas.getPret());
                startActivity(intent);
            }
        });

        lvAdidasiBd.setOnItemLongClickListener((parent, view, position, id) -> {
            if (listaAdidasi != null && position < listaAdidasi.size()) {
                Adidas adidas = listaAdidasi.get(position);
                salveazaInSharedPreferences(adidas);
                Toast.makeText(this, "Adăugat la favorite în SharedPreferences!", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        incarcaDateDinBd();
    }

    private void incarcaDateDinBd() {
        if (bdAdidas != null) {
            listaAdidasi = bdAdidas.getAdidasDAO().getAllAdidasi();
            seteazaAdapterCuSetari(listaAdidasi);
        }
    }

    private void seteazaAdapterCuSetari(List<Adidas> dateDeAfisat) {
        SharedPreferences prefs = getSharedPreferences("setari_prefs", MODE_PRIVATE);
        int dim = prefs.getInt("dimensiune_text", 18);
        String culoare = prefs.getString("culoare_text", "Negru");

        int colorInt = Color.BLACK;
        if ("Roșu".equalsIgnoreCase(culoare)) {
            colorInt = Color.RED;
        } else if ("Albastru".equalsIgnoreCase(culoare)) {
            colorInt = Color.BLUE;
        } else if ("Verde".equalsIgnoreCase(culoare)) {
            colorInt = Color.GREEN;
        }

        final int finalDim = dim;
        final int finalColor = colorInt;

        adapter = new ArrayAdapter<Adidas>(this, android.R.layout.simple_list_item_1, dateDeAfisat) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView text = view.findViewById(android.R.id.text1);
                if (text != null) {
                    text.setTextSize(finalDim);
                    text.setTextColor(finalColor);
                }
                return view;
            }
        };

        lvAdidasiBd.setAdapter(adapter);
    }

    private void salveazaInSharedPreferences(Adidas adidas) {
        SharedPreferences prefs = getSharedPreferences("favorite_prefs", MODE_PRIVATE);
        Set<String> favSet = new HashSet<>(prefs.getStringSet("favorite_set", new HashSet<>()));

        DecimalFormat df = new DecimalFormat("0.00");
        String textObiect = "Model: " + adidas.getModel() + " | Mărime: " + adidas.getMarime() + " | Culoare: " + adidas.getCuloare() + " | Preț: " + df.format(adidas.getPret()) + " RON";
        favSet.add(textObiect);

        SharedPreferences.Editor editor = prefs.edit();
        editor.putStringSet("favorite_set", favSet);
        editor.apply();
    }
}