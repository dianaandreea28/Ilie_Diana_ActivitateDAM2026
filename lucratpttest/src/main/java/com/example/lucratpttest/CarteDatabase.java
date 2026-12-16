package com.example.lucratpttest;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities={Carte.class}, version=1)
public abstract class CarteDatabase extends RoomDatabase {

    private static CarteDatabase instance;

    public abstract CarteDao getCarteDao();

    public static synchronized CarteDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            CarteDatabase.class, "carti.db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }

}