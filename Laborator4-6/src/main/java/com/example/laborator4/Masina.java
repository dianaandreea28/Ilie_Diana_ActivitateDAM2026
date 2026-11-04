package com.example.laborator4;

import android.os.Parcel;
import android.os.Parcelable;

public class Masina implements Parcelable {

    private int codMasina;
    private String model;
    private int nrUsi;
    private float pret;

    public Masina(int codMasina, String model, int nrUsi, float pret) {
        this.codMasina = codMasina;
        this.model = model;
        this.nrUsi = nrUsi;
        this.pret = pret;
    }


    protected Masina(Parcel in) {
        codMasina = in.readInt();
        model = in.readString();
        nrUsi = in.readInt();
        pret = in.readFloat();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(codMasina);
        dest.writeString(model);
        dest.writeInt(nrUsi);
        dest.writeFloat(pret);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Masina> CREATOR = new Creator<Masina>() {
        @Override
        public Masina createFromParcel(Parcel in) {
            return new Masina(in);
        }

        @Override
        public Masina[] newArray(int size) {
            return new Masina[size];
        }
    };
}
