package com.example.laborator10;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.text.DecimalFormat;

@Entity(tableName = "adidasi")
public class Adidas {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private String model;
    private int marime;
    private String culoare;
    private double pret;

    public Adidas() {
    }

    @Ignore
    public Adidas(long id, String model, int marime, String culoare, double pret) {
        this.id = id;
        this.model = model;
        this.marime = marime;
        this.culoare = culoare;
        this.pret = pret;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMarime() {
        return marime;
    }

    public void setMarime(int marime) {
        this.marime = marime;
    }

    public String getCuloare() {
        return culoare;
    }

    public void setCuloare(String culoare) {
        this.culoare = culoare;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("0.00");
        return "Model: " + model + " | Mărime: " + marime + " | Culoare: " + culoare + " | Preț: " + df.format(pret) + " RON";
    }
}