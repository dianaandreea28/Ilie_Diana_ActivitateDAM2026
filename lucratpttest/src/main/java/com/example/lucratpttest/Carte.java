package com.example.lucratpttest;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "carti")
public class Carte {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String titlu;
    private int numarPagini;

    public Carte(String titlu, int numarPagini) {
        this.titlu = titlu;
        this.numarPagini = numarPagini;
    }


    public int getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public int getNumarPagini() {
        return numarPagini;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public void setNumarPagini(int numarPagini) {
        this.numarPagini = numarPagini;
    }

    @Override
    public String toString() {
        return id+". "+titlu+", "+numarPagini+" pagini";
    }

}
