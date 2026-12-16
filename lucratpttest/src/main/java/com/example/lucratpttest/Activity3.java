package com.example.lucratpttest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Activity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView listView = findViewById(R.id.listView2);
        Intent intent = getIntent();
        String link = intent.getStringExtra("cheie_api");
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler=new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            String json = descarcaJson(link);
            ArrayList<String> titluri=new ArrayList<>();
            try
            {
                    JSONArray array=new JSONArray(json);
                    for(int i=0; i<array.length(); i++)
                    {
                        JSONObject object=array.getJSONObject(i);
                        titluri.add(object.getInt("id")+". "+object.getString("title"));
                    }

            }
            catch(Exception e)
            {
                e.printStackTrace();
            }

            handler.post(()-> {
                listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titluri));
            });


        });
    }

        String descarcaJson (String link){

            StringBuilder stringBuilder = new StringBuilder();
            try {
                URL url = new URL(link);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String linie;
                while ((linie = reader.readLine()) != null) {
                    stringBuilder.append(linie);
                }
                reader.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
            return stringBuilder.toString();
        }

}