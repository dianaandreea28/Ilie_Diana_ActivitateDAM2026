package com.example.lucratpttest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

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


        Button button = findViewById(R.id.button);
        Button button2=findViewById(R.id.button2);
        Button buttonActiv2=findViewById(R.id.buttonActiv2);
        Button button4=findViewById(R.id.button4);
        TextInputEditText textInputEditText = findViewById(R.id.textInputEditText);
        TextInputEditText textInputEditText2 = findViewById(R.id.textInputEditText2);
        ListView listViewCarti = findViewById(R.id.listViewCarti);

        CarteDao dao = CarteDatabase.getInstance(this).getCarteDao();
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        button.setOnClickListener(v -> {
            String titlu = textInputEditText.getText().toString();
            String numarPagini = textInputEditText2.getText().toString();
            int nrPagini = Integer.parseInt(numarPagini);

            Carte carteNoua = new Carte(titlu, nrPagini);

            executor.execute(() -> {
                dao.insert(carteNoua);

            });
        });


        button2.setOnClickListener(v -> {
            executor.execute(() -> {
                List<Carte> carti = dao.getCartiCuMaiMultePagini(0);


                handler.post(() -> {
                    listViewCarti.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, carti));
                });

            });
        });

        buttonActiv2.setOnClickListener(v-> {
            Intent intent=new Intent(this, Activity2.class);
            intent.putExtra("cheie_link", "https://example.com");
            startActivity(intent);


        });

        button4.setOnClickListener(v-> {
            Intent intent=new Intent(this, Activity3.class);

            intent.putExtra("cheie_api", "https://jsonplaceholder.typicode.com/posts");
            startActivity(intent);
        });

    }

}
