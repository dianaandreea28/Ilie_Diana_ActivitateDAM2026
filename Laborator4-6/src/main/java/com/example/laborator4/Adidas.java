package com.example.laborator4;

import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
import java.text.DecimalFormat;

public class Adidas implements Serializable, Parcelable {
    private String model;
    private int marime;
    private String culoare;
    private double pret;
    private String categorie;
    private String material;
    private boolean inStoc;
    private boolean editieLimitata;
    private int gradConfort;

    public Adidas(String model, int marime, String culoare, double pret, String categorie, String material, boolean inStoc, boolean editieLimitata, int gradConfort) {
        this.model = model;
        this.marime = marime;
        this.culoare = culoare;
        this.pret = pret;
        this.categorie = categorie;
        this.material = material;
        this.inStoc = inStoc;
        this.editieLimitata = editieLimitata;
        this.gradConfort = gradConfort;
    }

    protected Adidas(Parcel in) {
        model = in.readString();
        marime = in.readInt();
        culoare = in.readString();
        pret = in.readDouble();
        categorie = in.readString();
        material = in.readString();
        inStoc = in.readByte() != 0;
        editieLimitata = in.readByte() != 0;
        gradConfort = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(model);
        dest.writeInt(marime);
        dest.writeString(culoare);
        dest.writeDouble(pret);
        dest.writeString(categorie);
        dest.writeString(material);
        dest.writeByte((byte) (inStoc ? 1 : 0));
        dest.writeByte((byte) (editieLimitata ? 1 : 0));
        dest.writeInt(gradConfort);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Adidas> CREATOR = new Creator<Adidas>() {
        @Override
        public Adidas createFromParcel(Parcel in) {
            return new Adidas(in);
        }

        @Override
        public Adidas[] newArray(int size) {
            return new Adidas[size];
        }
    };

    public String getModel() {
        return model;
    }

    public int getMarime() {
        return marime;
    }

    public String getCuloare() {
        return culoare;
    }

    public double getPret() {
        return pret;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getMaterial() {
        return material;
    }

    public boolean isInStoc() {
        return inStoc;
    }

    public boolean isEditieLimitata() {
        return editieLimitata;
    }

    public int getGradConfort() {
        return gradConfort;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("0.00");
        return "Model: " + model + "\n" +
                "Preț: " + df.format(pret) + " RON\n" +
                "Mărime: " + marime + "\n" +
                "Stoc: " + (inStoc ? "Disponibil" : "Indisponibil") + "\n";

    }


}