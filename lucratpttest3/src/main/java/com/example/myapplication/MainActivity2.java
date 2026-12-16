package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ListView listView=findViewById(R.id.listview);

        Intent intent=getIntent();
        Bundle bundle=intent.getExtras();
        ArrayList<ToDo> todos=(ArrayList<ToDo>) bundle.getSerializable("todos");
        Executor executor = Executors.newSingleThreadExecutor();
        ToDoDatabase database= Room.databaseBuilder(this, ToDoDatabase.class, "database").build();
        ToDoDao toDoDao=database.getToDoDao();


        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, todos));

        listView.setOnItemLongClickListener((adapterView, v, i, l) -> {
            ToDo todo=todos.get(i);
            executor.execute(() -> {
                toDoDao.insert(todo);
            });
            return true;

        });

    }
}