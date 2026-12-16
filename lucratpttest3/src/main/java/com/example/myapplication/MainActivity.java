package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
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

        Button button=findViewById(R.id.button);
        Button button2=findViewById(R.id.button2);
        ArrayList<ToDo> todos=new ArrayList<>();
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        ToDoDatabase database= Room.databaseBuilder(this, ToDoDatabase.class, "database").build();
        ToDoDao dao=database.getToDoDao();


        button.setOnClickListener(v -> {
            executor.execute(() -> {
                String json = descarcaJson("https://jsonplaceholder.typicode.com/todos");
                try {
                    JSONArray array = new JSONArray(json);
                    for (int i = 0; i < 20; i++) {
                        JSONObject object = array.getJSONObject(i);
                        int id = object.getInt("id");
                        int userId = object.getInt("userId");
                        String title = object.getString("title");
                        boolean completed = object.getBoolean("completed");

                        ToDo todo = new ToDo(id, userId, title, completed);
                        todos.add(todo);
                    }
                    handler.post(() ->
                    {
                        Toast.makeText(getApplicationContext(), "Total: " + todos.size() + " todos", Toast.LENGTH_SHORT).show();
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(() -> Toast.makeText(getApplicationContext(), "Eroare: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }
            });


        });

        button2.setOnClickListener(v -> {
            Intent intent=new Intent(this, MainActivity2.class);
            Bundle bundle=new Bundle();
            bundle.putSerializable("todos", todos);
            intent.putExtras(bundle);
            startActivity(intent);
        });




    }

    String descarcaJson(String link)
    {
        StringBuilder stringBuilder=new StringBuilder();
        try {
            URL url = new URL(link);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String linie;
            while ((linie = reader.readLine()) != null) {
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