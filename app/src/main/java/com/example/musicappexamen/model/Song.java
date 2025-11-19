package com.example.musicappexamen.model;

import java.io.Serializable;

public class Song implements Serializable {
    private String nameSong;
    private String imageSong;
    private String bandSong;
    private short yearSong;
    private String lyrics;

    public Song() {
    }

    public Song(String nameSong, String imageSong, String bandSong, short yearSong, String lyrics) {
        this.nameSong = nameSong;
        this.imageSong = imageSong;
        this.bandSong = bandSong;
        this.yearSong = yearSong;
        this.lyrics = lyrics;
    }

    public String getNameSong() {
        return nameSong;
    }

    public String getImageSong() {
        return imageSong;
    }

    public String getBandSong() {
        return bandSong;
    }

    public short getYearSong() {
        return yearSong;
    }

    public String getLyrics() {
        return lyrics;
    }
}