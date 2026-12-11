package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AfisareAdidas extends AppCompatActivity {

    private ArrayList<Adidas> lista;
    ArrayList<AdidasiExistenti> listaExistenti = new ArrayList<>();

    private AdidasAdapter adapter=null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_afisare_adidas);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView lvAfisare = findViewById(R.id.lvAfisare);


        lista = (ArrayList<Adidas>) getIntent().getSerializableExtra("lista_adidas");


        if (lista != null) {
            //adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
            adapter=new AdidasAdapter(lista, this, R.layout.pt_adapter);
            lvAfisare.setAdapter(adapter);

            lvAfisare.setOnItemClickListener((parent, view, position, id) -> {
                Adidas adidasSelectat = lista.get(position);
                Intent intent = new Intent(AfisareAdidas.this, PreluareDateAdidas.class);
                intent.putExtra("adidas_editat", (Parcelable) adidasSelectat);
                intent.putExtra("pozitie", position);
                launcherEditare.launch(intent);
            });

            lvAfisare.setOnItemLongClickListener((parent, view, position, id) -> {
                Adidas adidasSters = lista.remove(position);
                adapter.notifyDataSetChanged();

                Toast.makeText(this, "A fost șters produsul: " + adidasSters.getModel(), Toast.LENGTH_SHORT).show();
                return true;
            });
        }
    }

    private final ActivityResultLauncher<Intent> launcherEditare = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Bundle bundle = result.getData().getBundleExtra("pachet_date");
                    int pozitie = result.getData().getIntExtra("pozitie", -1);
                    if (bundle != null && pozitie != -1) {
                        Adidas adidasModificat = bundle.getParcelable("obiect_adidas");
                        if (adidasModificat != null) {
                            lista.set(pozitie, adidasModificat);
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
            }
    );
}