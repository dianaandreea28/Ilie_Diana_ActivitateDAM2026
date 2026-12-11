package com.example.laborator10;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AdidasDao {

    @Insert
    void insert(Adidas adidas);

    @Query("SELECT * FROM adidasi")
    List<Adidas> getAllAdidasi();

    @Query("SELECT * FROM adidasi WHERE model = :modelCautat")
    List<Adidas> getByModel(String modelCautat);

    @Query("SELECT * FROM adidasi WHERE pret > :pretMinim")
    List<Adidas> getAdidasiScumpi(double pretMinim);

    @Query("SELECT COUNT(*) FROM adidasi")
    int getCount();

    @Update
    void update(Adidas adidas);

    @Delete
    void delete(Adidas adidas);

    @Query("DELETE FROM adidasi")
    void deleteAll();
}