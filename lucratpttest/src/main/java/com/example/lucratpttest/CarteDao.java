package com.example.lucratpttest;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CarteDao {

    @Insert
    void insert(Carte carte);

    @Query("SELECT * FROM carti Where carti.numarPagini > :minPagini")
    List<Carte> getCartiCuMaiMultePagini(int minPagini);
}
