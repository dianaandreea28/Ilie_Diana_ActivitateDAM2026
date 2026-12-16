package com.example.lucratpttest2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Toast;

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
            Button buton1=findViewById(R.id.button);
            Button buton2=findViewById(R.id.button2);

            Executor executor = Executors.newSingleThreadExecutor();
            Handler handler = new Handler(Looper.getMainLooper());
            ArrayList<Photo> photos=new ArrayList<>();


            buton1.setOnClickListener(v -> {
               executor.execute(() -> {
                  String json= descarcaJson("https://jsonplaceholder.typicode.com/photos");
                  try {
                      JSONArray array = new JSONArray(json);
                      photos.clear();
                      for (int i = 0; i < 20; i++) {
                          JSONObject object = array.getJSONObject(i);
                          int albumId = object.getInt("albumId");
                          int id = object.getInt("id");
                          String titlu = object.getString("title");
                          String url = object.getString("url");
                          String thumbnailUrl = object.getString("thumbnailUrl");

                          Photo photo=new Photo(thumbnailUrl, url, titlu, albumId, id);
                          photos.add(photo);


                      }
                      handler.post(()->
                      {
                          Toast.makeText(this, "Total: "+photos.size()+" photos", Toast.LENGTH_SHORT).show();
                      });
                  }
                  catch(Exception e)
                      {
                          e.printStackTrace();
                      }

               });
            });

            buton2.setOnClickListener(v -> {
                Intent intent=new Intent(this, MainActivity2.class);
                Bundle bundle=new Bundle();
                bundle.putSerializable("photos", photos);
                intent.putExtras(bundle);
                startActivity(intent);
            });

    }
    String descarcaJson(String link)
    {
        StringBuilder stringBuilder=new StringBuilder();
        try
        {
            URL url=new URL(link);
            HttpURLConnection connection=(HttpURLConnection) url.openConnection();

            BufferedReader reader=new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String linie;
            while((linie=reader.readLine())!=null)
            {
                stringBuilder.append(linie);
            }
            reader.close();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return stringBuilder.toString();
    }
}