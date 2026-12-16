package com.example.myapplication;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface ToDoDao {
    @Insert
    void insert(ToDo todo);

}
