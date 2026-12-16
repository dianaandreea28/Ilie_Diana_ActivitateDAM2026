package com.example.lucratpttest4;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;

@Dao
public interface ToDoDao {

@Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ToDo todo);
}
