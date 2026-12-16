package com.example.lucratpttest2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "carti")
public class Photo implements Serializable {
@PrimaryKey(autoGenerate = true)
    int id;
    int albumId;
    String title;
    String url;
    String thumbnailUrl;

    public Photo() {

    }

    public Photo(String thumbnailUrl, String url, String title, int albumId, int id) {
        this.thumbnailUrl = thumbnailUrl;
        this.url = url;
        this.title = title;
        this.albumId = albumId;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    @Override
    public String toString() {
        return id+". "+title+" (album "+albumId+")\n"+thumbnailUrl+"\n"+url+"\n";
    }
}
