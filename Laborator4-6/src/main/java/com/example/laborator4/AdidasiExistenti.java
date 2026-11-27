package com.example.laborator4;

import android.graphics.Bitmap;

public class AdidasiExistenti {
    private String text;
    private Bitmap imagine;
    private String link;

    public AdidasiExistenti(String text, Bitmap imagine, String link) {
        this.text = text;
        this.imagine = imagine;
        this.link = link;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public void setImagine(Bitmap imagine) {
        this.imagine = imagine;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}