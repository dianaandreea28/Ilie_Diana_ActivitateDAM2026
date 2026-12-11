package com.example.laborator10;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities={Adidas.class}, version=1)
public abstract class AdidasDatabase extends RoomDatabase{

    public abstract AdidasDao getAdidasDAO();

}
