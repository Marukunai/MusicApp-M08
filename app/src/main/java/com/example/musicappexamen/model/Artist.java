package com.example.musicappexamen.model;

import java.io.Serializable;
import java.util.List;

public class Artist implements Serializable {
    private String nameArtist;
    private String imageArtist;
    private String infoArtist;
    private List<Cd> cds;

    public Artist() {
    }

    public Artist(String nameArtist, String imageArtist, String infoArtist, List<Cd> cds) {
        this.nameArtist = nameArtist;
        this.imageArtist = imageArtist;
        this.infoArtist = infoArtist;
        this.cds = cds;
    }

    public String getNameArtist() {
        return nameArtist;
    }

    public String getImageArtist() {
        return imageArtist;
    }

    public String getInfoArtist() {
        return infoArtist;
    }

    public List<Cd> getCds() {
        return cds;
    }

}