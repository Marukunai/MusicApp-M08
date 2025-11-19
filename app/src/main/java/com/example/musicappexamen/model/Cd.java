package com.example.musicappexamen.model;

import java.io.Serializable;
import java.util.List;

public class Cd implements Serializable {
    private String nameCd;
    private String bandCd;
    private String imageCd;
    private String infoCd;
    private List<Song> songs;

    public Cd() {
    }

    public Cd(String nameCd, String bandCd, String imageCd, String infoCd, List<Song> songs) {
        this.nameCd = nameCd;
        this.bandCd = bandCd;
        this.imageCd = imageCd;
        this.infoCd = infoCd;
        this.songs = songs;
    }

    public String getNameCd() {
        return nameCd;
    }

    public String getBandCd() {
        return bandCd;
    }

    public String getImageCd() {
        return imageCd;
    }

    public List<Song> getSongs() {
        return songs;
    }
}