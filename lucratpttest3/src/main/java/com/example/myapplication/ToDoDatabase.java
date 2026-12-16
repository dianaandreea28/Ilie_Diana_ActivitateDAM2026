package com.example.myapplication;

import androidx.room.Database;
import androidx.room.Insert;
import androidx.room.RoomDatabase;

@Database(entities = {ToDo.class}, version = 1)
public abstract class ToDoDatabase extends RoomDatabase {

public abstract ToDoDao getToDoDao();


}
