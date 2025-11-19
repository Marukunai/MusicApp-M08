package com.example.musicappexamen.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.musicappexamen.R;
import com.example.musicappexamen.adapters.ArtistAdapter;
import com.example.musicappexamen.model.Artist;
import com.example.musicappexamen.model.Cd;
import com.example.musicappexamen.model.Song;

import java.util.ArrayList;
import java.util.List;

public class ArtistListFragment extends Fragment {

    public ArtistListFragment() {
    }

    public static List<Artist> createArtistData() {
        List<Cd> cds = new ArrayList<>();
        List<Song> songs = new ArrayList<>();
        List<Artist> artists = new ArrayList<>();

        String lyrics = "Load up on guns, bring your friends\n" +
                "It's fun to lose and to pretend\n" +
                "She's over-bored and self-assured\n" +
                "Oh, no, I know a dirty word\n" +
                "\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello\n" +
                "\n" +
                "With the lights out\n" +
                "It's less dangerous\n" +
                "Here we are now, entertain us\n" +
                "I feel stupid and contagious\n" +
                "Here we are now, entertain us\n" +
                "A mulatto, an albino\n" +
                "A mosquito, my libido\n" +
                "Yeah, hey, yay\n" +
                "\n" +
                "I'm worse at what I do best\n" +
                "And for this gift I feel blessed\n" +
                "Our little group has always been\n" +
                "And always will until the end\n" +
                "\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello\n" +
                "\n" +
                "With the lights out\n" +
                "It's less dangerous\n" +
                "Here we are now, entertain us\n" +
                "I feel stupid and contagious\n" +
                "Here we are now, entertain us\n" +
                "A mulatto, an albino\n" +
                "A mosquito, my libido\n" +
                "Yeah, hey, yay\n" +
                "\n" +
                "And I forget just why I taste\n" +
                "Oh, yeah, I guess it makes me smile\n" +
                "I found it hard, it's hard to find\n" +
                "Well, whatever, nevermind\n" +
                "\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello, how low\n" +
                "Hello, hello, hello\n" +
                "\n" +
                "With the lights out\n" +
                "It's less dangerous\n" +
                "Here we are now, entertain us\n" +
                "I feel stupid and contagious\n" +
                "Here we are now, entertain us\n" +
                "A mulatto, an albino\n" +
                "A mosquito, my libido\n" +
                "\n" +
                "A denial, a denial, a denial\n" +
                "A denial, a denial, a denial\n" +
                "A denial, a denial, a denial";
        //cds
        //1
        Song song11 = new Song("Title Song1 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        Song song12 = new Song("Title Song2 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        Song song13 = new Song("Title Song3 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        Song song14 = new Song("Title Song4 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        Song song15 = new Song("Title Song5 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        Song song16 = new Song("Title Song6 CD 1", "Name Band 1", "https://joanseculi.com/images/cds/cd01.jpg", (short) 2010,
                lyrics);
        List<Song> songs1 = new ArrayList<>();
        songs1.add(song11);
        songs1.add(song12);
        songs1.add(song13);
        songs1.add(song14);
        songs1.add(song15);
        songs1.add(song16);


        Cd cd1 = new Cd("Name CD 1", "https://joanseculi.com/images/cds/cd01.jpg", "Name Band 1",
                "This is a description of the band 1, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs1);


        //2
        Song song21 = new Song("Title Song1 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);
        Song song22 = new Song("Title Song2 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);
        Song song23 = new Song("Title Song3 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);
        Song song24 = new Song("Title Song4 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);
        Song song25 = new Song("Title Song5 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);
        Song song26 = new Song("Title Song6 CD 2", "Name Band 2", "https://joanseculi.com/images/cds/cd02.jpg", (short) 2010,
                lyrics);

        List<Song> songs2 = new ArrayList<>();
        songs2.add(song21);
        songs2.add(song22);
        songs2.add(song23);
        songs2.add(song24);
        songs2.add(song25);
        songs2.add(song26);


        Cd cd2 = new Cd("Name CD 2", "https://joanseculi.com/images/cds/cd02.jpg", "Name Band 2",
                "This is a description of the band 2, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs2);

        //3
        Song song31 = new Song("Title Song1 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);
        Song song32 = new Song("Title Song2 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);
        Song song33 = new Song("Title Song3 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);
        Song song34 = new Song("Title Song4 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);
        Song song35 = new Song("Title Song5 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);
        Song song36 = new Song("Title Song6 CD 3", "Name Band 3", "https://joanseculi.com/images/cds/cd03.jpg", (short) 2015,
                lyrics);

        List<Song> songs3 = new ArrayList<>();
        songs3.add(song31);
        songs3.add(song32);
        songs3.add(song33);
        songs3.add(song34);
        songs3.add(song35);
        songs3.add(song36);


        Cd cd3 = new Cd("Name CD 3", "https://joanseculi.com/images/cds/cd03.jpg", "Name Band 3",
                "This is a description of the band 3, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs3);

        //4
        Song song41 = new Song("Title Song1 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);
        Song song42 = new Song("Title Song2 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);
        Song song43 = new Song("Title Song3 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);
        Song song44 = new Song("Title Song4 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);
        Song song45 = new Song("Title Song5 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);
        Song song46 = new Song("Title Song6 CD 4", "Name Band 4", "https://joanseculi.com/images/cds/cd04.jpg", (short) 2015,
                lyrics);

        List<Song> songs4 = new ArrayList<>();
        songs4.add(song41);
        songs4.add(song42);
        songs4.add(song43);
        songs4.add(song44);
        songs4.add(song45);
        songs4.add(song46);

        Cd cd4 = new Cd("Name CD 4", "https://joanseculi.com/images/cds/cd04.jpg", "Name Band 4",
                "This is a description of the band 4, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs4);

        //5
        Song song51 = new Song("Title Song1 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);
        Song song52 = new Song("Title Song2 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);
        Song song53 = new Song("Title Song3 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);
        Song song54 = new Song("Title Song4 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);
        Song song55 = new Song("Title Song5 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);
        Song song56 = new Song("Title Song6 CD 5", "Name Band 5", "https://joanseculi.com/images/cds/cd05.jpg", (short) 2015,
                lyrics);

        List<Song> songs5 = new ArrayList<>();
        songs5.add(song51);
        songs5.add(song52);
        songs5.add(song53);
        songs5.add(song54);
        songs5.add(song55);
        songs5.add(song56);

        Cd cd5 = new Cd("Name Cd 5", "https://joanseculi.com/images/cds/cd05.jpg", "Name Band 5",
                "This is a description of the band 5, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs5);

        //6
        Song song61 = new Song("Title Song1 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);
        Song song62 = new Song("Title Song2 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);
        Song song63 = new Song("Title Song3 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);
        Song song64 = new Song("Title Song4 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);
        Song song65 = new Song("Title Song5 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);
        Song song66 = new Song("Title Song6 CD 6", "Name Band 6", "https://joanseculi.com/images/cds/cd06.jpg", (short) 2015,
                lyrics);

        List<Song> songs6 = new ArrayList<>();
        songs6.add(song61);
        songs6.add(song62);
        songs6.add(song63);
        songs6.add(song64);
        songs6.add(song65);
        songs6.add(song66);

        Cd cd6 = new Cd("Name CD 6", "https://joanseculi.com/images/cds/cd06.jpg", "Name Band 6",
                "This is a description of the band 6, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs6);

        //7
        Song song71 = new Song("Title Song1 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);
        Song song72 = new Song("Title Song2 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);
        Song song73 = new Song("Title Song3 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);
        Song song74 = new Song("Title Song4 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);
        Song song75 = new Song("Title Song5 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);
        Song song76 = new Song("Title Song6 CD 7", "Name Band 7", "https://joanseculi.com/images/cds/cd07.jpg", (short) 2015,
                lyrics);

        List<Song> songs7 = new ArrayList<>();
        songs7.add(song71);
        songs7.add(song72);
        songs7.add(song73);
        songs7.add(song74);
        songs7.add(song75);
        songs7.add(song76);

        Cd cd7 = new Cd("Name CD 7", "https://joanseculi.com/images/cds/cd07.jpg", "Name Band 7",
                "This is a description of the band 7, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs7);

        //8
        Song song81 = new Song("Title Song1 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);
        Song song82 = new Song("Title Song2 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);
        Song song83 = new Song("Title Song3 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);
        Song song84 = new Song("Title Song4 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);
        Song song85 = new Song("Title Song5 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);
        Song song86 = new Song("Title Song6 CD 8", "Name Band 8", "https://joanseculi.com/images/cds/cd08.jpg", (short) 2015,
                lyrics);

        List<Song> songs8 = new ArrayList<>();
        songs8.add(song81);
        songs8.add(song82);
        songs8.add(song83);
        songs8.add(song84);
        songs8.add(song85);
        songs8.add(song86);

        Cd cd8 = new Cd("Name CD 8", "https://joanseculi.com/images/cds/cd08.jpg", "Name Band 8",
                "This is a description of the band 8, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs8);

        //9
        Song song91 = new Song("Title Song1 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);
        Song song92 = new Song("Title Song2 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);
        Song song93 = new Song("Title Song3 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);
        Song song94 = new Song("Title Song4 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);
        Song song95 = new Song("Title Song5 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);
        Song song96 = new Song("Title Song6 CD 9", "Name Band 9", "https://joanseculi.com/images/cds/cd09.jpg", (short) 2015,
                lyrics);

        List<Song> songs9 = new ArrayList<>();
        songs9.add(song91);
        songs9.add(song92);
        songs9.add(song93);
        songs9.add(song94);
        songs9.add(song95);
        songs9.add(song96);

        Cd cd9 = new Cd("Name CD 9", "https://joanseculi.com/images/cds/cd09.jpg", "Name Band 9",
                "This is a description of the band 9, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs9);

        //10
        Song song101 = new Song("Title Song1 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);
        Song song102 = new Song("Title Song2 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);
        Song song103 = new Song("Title Song3 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);
        Song song104 = new Song("Title Song4 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);
        Song song105 = new Song("Title Song5 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);
        Song song106 = new Song("Title Song6 CD 10", "Name Band 10", "https://joanseculi.com/images/cds/cd10.jpg", (short) 2010,
                lyrics);

        List<Song> songs10 = new ArrayList<>();
        songs10.add(song101);
        songs10.add(song102);
        songs10.add(song103);
        songs10.add(song104);
        songs10.add(song105);
        songs10.add(song106);

        Cd cd10 = new Cd("Name CD 10", "https://joanseculi.com/images/cds/cd10.jpg", "Name Band 10",
                "This is a description of the band 10, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs10);


        //11
        Song song111 = new Song("Title Song1 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);
        Song song112 = new Song("Title Song2 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);
        Song song113 = new Song("Title Song3 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);
        Song song114 = new Song("Title Song4 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);
        Song song115 = new Song("Title Song5 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);
        Song song116 = new Song("Title Song6 CD 11", "Name Band 11", "https://joanseculi.com/images/cds/cd11.jpg", (short) 2010,
                lyrics);

        List<Song> songs11 = new ArrayList<>();
        songs11.add(song111);
        songs11.add(song112);
        songs11.add(song113);
        songs11.add(song114);
        songs11.add(song115);
        songs11.add(song116);

        Cd cd11 = new Cd("Name CD 11", "https://joanseculi.com/images/cds/cd11.jpg", "Name Band 11",
                "This is a description of the band 11, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs11);


        //12
        Song song121 = new Song("Title Song1 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);
        Song song122 = new Song("Title Song2 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);
        Song song123 = new Song("Title Song3 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);
        Song song124 = new Song("Title Song4 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);
        Song song125 = new Song("Title Song5 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);
        Song song126 = new Song("Title Song6 CD 12", "Name Band 12", "https://joanseculi.com/images/cds/cd12.jpg", (short) 2010,
                lyrics);

        List<Song> songs12 = new ArrayList<>();
        songs12.add(song121);
        songs12.add(song122);
        songs12.add(song123);
        songs12.add(song124);
        songs12.add(song125);
        songs12.add(song126);

        Cd cd12 = new Cd("Name CD 12", "https://joanseculi.com/images/cds/cd12.jpg", "Name Band 12",
                "This is a description of the band 12, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs12);

        //13
        Song song131 = new Song("Title Song1 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);
        Song song132 = new Song("Title Song2 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);
        Song song133 = new Song("Title Song3 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);
        Song song134 = new Song("Title Song4 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);
        Song song135 = new Song("Title Song5 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);
        Song song136 = new Song("Title Song6 CD 13", "Name Band 13", "https://joanseculi.com/images/cds/cd13.jpg", (short) 2010,
                lyrics);

        List<Song> songs13 = new ArrayList<>();
        songs13.add(song131);
        songs13.add(song132);
        songs13.add(song133);
        songs13.add(song134);
        songs13.add(song135);
        songs13.add(song136);

        Cd cd13 = new Cd("Name CD 13", "https://joanseculi.com/images/cds/cd13.jpg", "Name Band 13",
                "This is a description of the band 13, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs13);

        //14
        Song song141 = new Song("Title Song1 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);
        Song song142 = new Song("Title Song2 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);
        Song song143 = new Song("Title Song3 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);
        Song song144 = new Song("Title Song4 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);
        Song song145 = new Song("Title Song5 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);
        Song song146 = new Song("Title Song6 CD 14", "Name Band 14", "https://joanseculi.com/images/cds/cd14.jpg", (short) 2010,
                lyrics);

        List<Song> songs14 = new ArrayList<>();
        songs14.add(song141);
        songs14.add(song142);
        songs14.add(song143);
        songs14.add(song144);
        songs14.add(song145);
        songs14.add(song146);

        Cd cd14 = new Cd("Name CD 14", "https://joanseculi.com/images/cds/cd14.jpg", "Name Band 14",
                "This is a description of the band 14, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs14);


        //15
        Song song151 = new Song("Title Song1 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);
        Song song152 = new Song("Title Song2 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);
        Song song153 = new Song("Title Song3 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);
        Song song154 = new Song("Title Song4 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);
        Song song155 = new Song("Title Song5 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);
        Song song156 = new Song("Title Song6 CD 15", "Name Band 15", "https://joanseculi.com/images/cds/cd15.jpg", (short) 2010,
                lyrics);

        List<Song> songs15 = new ArrayList<>();
        songs15.add(song151);
        songs15.add(song152);
        songs15.add(song153);
        songs15.add(song154);
        songs15.add(song155);
        songs15.add(song156);

        Cd cd15 = new Cd("Name CD 15", "https://joanseculi.com/images/cds/cd15.jpg", "Name Band 15",
                "This is a description of the band 15, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs15);

        //16
        Song song161 = new Song("Title Song1 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);
        Song song162 = new Song("Title Song2 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);
        Song song163 = new Song("Title Song3 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);
        Song song164 = new Song("Title Song4 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);
        Song song165 = new Song("Title Song5 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);
        Song song166 = new Song("Title Song6 CD 16", "Name Band 16", "https://joanseculi.com/images/cds/cd16.jpg", (short) 2010,
                lyrics);

        List<Song> songs16 = new ArrayList<>();
        songs16.add(song161);
        songs16.add(song162);
        songs16.add(song163);
        songs16.add(song164);
        songs16.add(song165);
        songs16.add(song166);

        Cd cd16 = new Cd("Name CD 16", "https://joanseculi.com/images/cds/cd16.jpg", "Name Band 16",
                "This is a description of the band 16, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs16);


        //17
        Song song171 = new Song("Title Song1 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);
        Song song172 = new Song("Title Song2 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);
        Song song173 = new Song("Title Song3 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);
        Song song174 = new Song("Title Song4 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);
        Song song175 = new Song("Title Song5 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);
        Song song176 = new Song("Title Song6 CD 17", "Name Band 17", "https://joanseculi.com/images/cds/cd17.jpg", (short) 2010,
                lyrics);

        List<Song> songs17 = new ArrayList<>();
        songs17.add(song171);
        songs17.add(song172);
        songs17.add(song173);
        songs17.add(song174);
        songs17.add(song175);
        songs17.add(song176);

        Cd cd17 = new Cd("Name CD 17", "https://joanseculi.com/images/cds/cd17.jpg", "Name Band 17",
                "This is a description of the band 17, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs17);


        //19
        Song song191 = new Song("Title Song1 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);
        Song song192 = new Song("Title Song2 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);
        Song song193 = new Song("Title Song3 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);
        Song song194 = new Song("Title Song4 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);
        Song song195 = new Song("Title Song5 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);
        Song song196 = new Song("Title Song6 CD 19", "Name Band 19", "https://joanseculi.com/images/cds/cd19.jpg", (short) 2010,
                lyrics);

        List<Song> songs19 = new ArrayList<>();
        songs19.add(song191);
        songs19.add(song192);
        songs19.add(song193);
        songs19.add(song194);
        songs19.add(song195);
        songs19.add(song196);

        Cd cd19 = new Cd("Name CD 19", "https://joanseculi.com/images/cds/cd19.jpg", "Name Band 19",
                "This is a description of the band 19, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs19);

        //20
        Song song201 = new Song("Title Song1 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);
        Song song202 = new Song("Title Song2 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);
        Song song203 = new Song("Title Song3 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);
        Song song204 = new Song("Title Song4 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);
        Song song205 = new Song("Title Song5 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);
        Song song206 = new Song("Title Song6 CD 20", "Name Band 20", "https://joanseculi.com/images/cds/cd20.jpg", (short) 2010,
                lyrics);

        List<Song> songs20 = new ArrayList<>();
        songs20.add(song201);
        songs20.add(song202);
        songs20.add(song203);
        songs20.add(song204);
        songs20.add(song205);
        songs20.add(song206);

        Cd cd20 = new Cd("Name CD 20", "https://joanseculi.com/images/cds/cd20.jpg", "Name Band 20",
                "This is a description of the band 20, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs20);


        //21
        Song song211 = new Song("Title Song1 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);
        Song song212 = new Song("Title Song2 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);
        Song song213 = new Song("Title Song3 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);
        Song song214 = new Song("Title Song4 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);
        Song song215 = new Song("Title Song5 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);
        Song song216 = new Song("Title Song6 CD 21", "Name Band 21", "https://joanseculi.com/images/cds/cd21.jpg", (short) 2010,
                lyrics);

        List<Song> songs21 = new ArrayList<>();
        songs21.add(song211);
        songs21.add(song212);
        songs21.add(song213);
        songs21.add(song214);
        songs21.add(song215);
        songs21.add(song216);

        Cd cd21 = new Cd("Name CD 21", "https://joanseculi.com/images/cds/cd21.jpg", "Name Band 21",
                "This is a description of the band 21, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs21);

        //22
        Song song221 = new Song("Title Song1 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);
        Song song222 = new Song("Title Song2 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);
        Song song223 = new Song("Title Song3 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);
        Song song224 = new Song("Title Song4 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);
        Song song225 = new Song("Title Song5 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);
        Song song226 = new Song("Title Song6 CD 22", "Name Band 22", "https://joanseculi.com/images/cds/cd22.jpg", (short) 2010,
                lyrics);

        List<Song> songs22 = new ArrayList<>();
        songs22.add(song221);
        songs22.add(song222);
        songs22.add(song223);
        songs22.add(song224);
        songs22.add(song225);
        songs22.add(song226);

        Cd cd22 = new Cd("Name CD 22", "https://joanseculi.com/images/cds/cd22.jpg", "Name Band 22",
                "This is a description of the band 22, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs22);

        //23
        Song song231 = new Song("Title Song1 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);
        Song song232 = new Song("Title Song2 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);
        Song song233 = new Song("Title Song3 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);
        Song song234 = new Song("Title Song4 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);
        Song song235 = new Song("Title Song5 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);
        Song song236 = new Song("Title Song6 CD 23", "Name Band 23", "https://joanseculi.com/images/cds/cd23.jpg", (short) 2010,
                lyrics);

        List<Song> songs23 = new ArrayList<>();
        songs23.add(song231);
        songs23.add(song232);
        songs23.add(song233);
        songs23.add(song234);
        songs23.add(song235);
        songs23.add(song236);

        Cd cd23 = new Cd("Name CD 23", "https://joanseculi.com/images/cds/cd23.jpg", "Name Band 23",
                "This is a description of the band 23, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs23);


        //24
        Song song241 = new Song("Title Song1 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);
        Song song242 = new Song("Title Song2 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);
        Song song243 = new Song("Title Song3 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);
        Song song244 = new Song("Title Song4 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);
        Song song245 = new Song("Title Song5 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);
        Song song246 = new Song("Title Song6 CD 24", "Name Band 24", "https://joanseculi.com/images/cds/cd24.jpg", (short) 2010,
                lyrics);

        List<Song> songs24 = new ArrayList<>();
        songs24.add(song241);
        songs24.add(song242);
        songs24.add(song243);
        songs24.add(song244);
        songs24.add(song245);
        songs24.add(song246);

        Cd cd24 = new Cd("Name CD 24", "https://joanseculi.com/images/cds/cd24.jpg", "Name Band 24",
                "This is a description of the band 24, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs24);

        //25
        Song song251 = new Song("Title Song1 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);
        Song song252 = new Song("Title Song2 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);
        Song song253 = new Song("Title Song3 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);
        Song song254 = new Song("Title Song4 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);
        Song song255 = new Song("Title Song5 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);
        Song song256 = new Song("Title Song6 CD 25", "Name Band 25", "https://joanseculi.com/images/cds/cd25.jpg", (short) 2010,
                lyrics);

        List<Song> songs25 = new ArrayList<>();
        songs25.add(song251);
        songs25.add(song252);
        songs25.add(song253);
        songs25.add(song254);
        songs25.add(song255);
        songs25.add(song256);

        Cd cd25 = new Cd("Name CD 25", "https://joanseculi.com/images/cds/cd25.jpg", "Name Band 25",
                "This is a description of the band 25, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs25);

        //26
        Song song261 = new Song("Title Song1 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);
        Song song262 = new Song("Title Song2 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);
        Song song263 = new Song("Title Song3 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);
        Song song264 = new Song("Title Song4 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);
        Song song265 = new Song("Title Song5 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);
        Song song266 = new Song("Title Song6 CD 26", "Name Band 26", "https://joanseculi.com/images/cds/cd26.jpg", (short) 2010,
                lyrics);

        List<Song> songs26 = new ArrayList<>();
        songs26.add(song261);
        songs26.add(song262);
        songs26.add(song263);
        songs26.add(song264);
        songs26.add(song265);
        songs26.add(song266);

        Cd cd26 = new Cd("Name CD 26", "https://joanseculi.com/images/cds/cd26.jpg", "Name Band 26",
                "This is a description of the band 26, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs26);

        //27
        Song song271 = new Song("Title Song1 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song272 = new Song("Title Song2 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song273 = new Song("Title Song3 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song274 = new Song("Title Song4 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song275 = new Song("Title Song5 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song276 = new Song("Title Song6 CD 27", "Name Band 27", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);

        List<Song> songs27 = new ArrayList<>();
        songs27.add(song271);
        songs27.add(song272);
        songs27.add(song273);
        songs27.add(song274);
        songs27.add(song275);
        songs27.add(song276);

        Cd cd27 = new Cd("Name CD 27", "https://joanseculi.com/images/cds/cd27.jpg", "Name Band 27",
                "This is a description of the band 27, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs27);

        //28
        Song song281 = new Song("Title Song1 CD 28", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);
        Song song282 = new Song("Title Song2 CD 28", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);
        Song song283 = new Song("Title Song3 CD 28", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);
        Song song284 = new Song("Title Song4 CD 28", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);
        Song song285 = new Song("Title Song5 CD 28", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);
        Song song286 = new Song("Title Song6 CD 278", "Name Band 28", "https://joanseculi.com/images/cds/cd28.jpg", (short) 2010,
                lyrics);

        List<Song> songs28 = new ArrayList<>();
        songs28.add(song281);
        songs28.add(song282);
        songs28.add(song283);
        songs28.add(song284);
        songs28.add(song285);
        songs28.add(song286);

        Cd cd28 = new Cd("Name CD 28", "https://joanseculi.com/images/cds/cd28.jpg", "Name Band 28",
                "This is a description of the band 28, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs28);


        //29
        Song song291 = new Song("Title Song1 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);
        Song song292 = new Song("Title Song2 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);
        Song song293 = new Song("Title Song3 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);
        Song song294 = new Song("Title Song4 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);
        Song song295 = new Song("Title Song5 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);
        Song song296 = new Song("Title Song6 CD 29", "Name Band 29", "https://joanseculi.com/images/cds/cd29.jpg", (short) 2010,
                lyrics);

        List<Song> songs29 = new ArrayList<>();
        songs29.add(song291);
        songs29.add(song292);
        songs29.add(song293);
        songs29.add(song294);
        songs29.add(song295);
        songs29.add(song296);

        Cd cd29 = new Cd("Name CD 29", "https://joanseculi.com/images/cds/cd29.jpg", "Name Band 29",
                "This is a description of the band 29, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs29);


        //30
        Song song301 = new Song("Title Song1 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song302 = new Song("Title Song2 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song303 = new Song("Title Song3 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song304 = new Song("Title Song4 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song305 = new Song("Title Song5 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);
        Song song306 = new Song("Title Song6 CD 30", "Name Band 30", "https://joanseculi.com/images/cds/cd27.jpg", (short) 2010,
                lyrics);

        List<Song> songs30 = new ArrayList<>();
        songs30.add(song301);
        songs30.add(song302);
        songs30.add(song303);
        songs30.add(song304);
        songs30.add(song305);
        songs30.add(song306);

        Cd cd30 = new Cd("Name CD 30", "https://joanseculi.com/images/cds/cd30.jpg", "Name Band 30",
                "This is a description of the band 30, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs30);


        //31
        Song song311 = new Song("Title Song1 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);
        Song song312 = new Song("Title Song2 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);
        Song song313 = new Song("Title Song3 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);
        Song song314 = new Song("Title Song4 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);
        Song song315 = new Song("Title Song5 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);
        Song song316 = new Song("Title Song6 CD 31", "Name Band 31", "https://joanseculi.com/images/cds/cd31.jpg", (short) 2010,
                lyrics);

        List<Song> songs31 = new ArrayList<>();
        songs31.add(song311);
        songs31.add(song312);
        songs31.add(song313);
        songs31.add(song314);
        songs31.add(song315);
        songs31.add(song316);

        Cd cd31 = new Cd("Name CD 31", "https://joanseculi.com/images/cds/cd31.jpg", "Name Band 31",
                "This is a description of the band 31, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs31);


        //32
        Song song321 = new Song("Title Song1 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);
        Song song322 = new Song("Title Song2 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);
        Song song323 = new Song("Title Song3 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);
        Song song324 = new Song("Title Song4 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);
        Song song325 = new Song("Title Song5 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);
        Song song326 = new Song("Title Song6 CD 32", "Name Band 32", "https://joanseculi.com/images/cds/cd32.jpg", (short) 2010,
                lyrics);

        List<Song> songs32 = new ArrayList<>();
        songs32.add(song321);
        songs32.add(song322);
        songs32.add(song323);
        songs32.add(song324);
        songs32.add(song325);
        songs32.add(song326);

        Cd cd32 = new Cd("Name CD 32", "https://joanseculi.com/images/cds/cd32.jpg", "Name Band 32",
                "This is a description of the band 32, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs32);


        //33
        Song song331 = new Song("Title Song1 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);
        Song song332 = new Song("Title Song2 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);
        Song song333 = new Song("Title Song3 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);
        Song song334 = new Song("Title Song4 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);
        Song song335 = new Song("Title Song5 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);
        Song song336 = new Song("Title Song6 CD 33", "Name Band 33", "https://joanseculi.com/images/cds/cd33.jpg", (short) 2010,
                lyrics);

        List<Song> songs33 = new ArrayList<>();
        songs33.add(song331);
        songs33.add(song332);
        songs33.add(song333);
        songs33.add(song334);
        songs33.add(song335);
        songs33.add(song336);

        Cd cd33 = new Cd("Name CD 33", "https://joanseculi.com/images/cds/cd33.jpg", "Name Band 33",
                "This is a description of the band 33, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs33);


        //34
        Song song341 = new Song("Title Song1 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);
        Song song342 = new Song("Title Song2 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);
        Song song343 = new Song("Title Song3 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);
        Song song344 = new Song("Title Song4 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);
        Song song345 = new Song("Title Song5 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);
        Song song346 = new Song("Title Song6 CD 34", "Name Band 34", "https://joanseculi.com/images/cds/cd34.jpg", (short) 2010,
                lyrics);

        List<Song> songs34 = new ArrayList<>();
        songs34.add(song341);
        songs34.add(song342);
        songs34.add(song343);
        songs34.add(song344);
        songs34.add(song345);
        songs34.add(song346);

        Cd cd34 = new Cd("Name CD 34", "https://joanseculi.com/images/cds/cd34.jpg", "Name Band 34",
                "This is a description of the band 34, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs34);

        //35
        Song song351 = new Song("Title Song1 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);
        Song song352 = new Song("Title Song2 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);
        Song song353 = new Song("Title Song3 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);
        Song song354 = new Song("Title Song4 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);
        Song song355 = new Song("Title Song5 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);
        Song song356 = new Song("Title Song6 CD 35", "Name Band 35", "https://joanseculi.com/images/cds/cd35.jpg", (short) 2010,
                lyrics);

        List<Song> songs35 = new ArrayList<>();
        songs35.add(song351);
        songs35.add(song352);
        songs35.add(song353);
        songs35.add(song354);
        songs35.add(song355);
        songs35.add(song356);

        Cd cd35 = new Cd("Name CD 35", "https://joanseculi.com/images/cds/cd35.jpg", "Name Band 35",
                "This is a description of the band 35, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs35);


        //36
        Song song361 = new Song("Title Song1 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);
        Song song362 = new Song("Title Song2 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);
        Song song363 = new Song("Title Song3 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);
        Song song364 = new Song("Title Song4 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);
        Song song365 = new Song("Title Song5 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);
        Song song366 = new Song("Title Song6 CD 36", "Name Band 36", "https://joanseculi.com/images/cds/cd36.jpg", (short) 2010,
                lyrics);

        List<Song> songs36 = new ArrayList<>();
        songs36.add(song361);
        songs36.add(song362);
        songs36.add(song363);
        songs36.add(song364);
        songs36.add(song365);
        songs36.add(song366);

        Cd cd36 = new Cd("Name CD 36", "https://joanseculi.com/images/cds/cd36.jpg", "Name Band 36",
                "This is a description of the band 36, this constains information about the genre, the members of the band and also it contains the history of the band.",
                songs36);

        //cds

        cds.add(cd6);
        cds.add(cd7);
        cds.add(cd8);
        cds.add(cd9);
        cds.add(cd10);
        cds.add(cd11);
        cds.add(cd1);
        cds.add(cd2);
        cds.add(cd3);
        cds.add(cd4);
        cds.add(cd5);

        //Songs
        songs.add(song71);
        songs.add(song301);
        songs.add(song281);
        songs.add(song251);
        songs.add(song221);
        songs.add(song101);

        songs.add(song322);
        songs.add(song222);
        songs.add(song312);
        songs.add(song152);
        songs.add(song102);
        songs.add(song62);

        songs.add(song23);
        songs.add(song243);
        songs.add(song223);
        songs.add(song193);
        songs.add(song173);
        songs.add(song63);

        songs.add(song14);
        songs.add(song24);
        songs.add(song34);
        songs.add(song44);
        songs.add(song54);
        songs.add(song64);

        songs.add(song15);
        songs.add(song25);
        songs.add(song115);
        songs.add(song105);
        songs.add(song95);
        songs.add(song85);


        //Artist
        //Artist 01 The Weekend

        List<Cd> cds01 = new ArrayList<>();
        cds01.add(cd11);
        cds01.add(cd21);
        cds01.add(cd22);
        cds01.add(cd23);
        artists.add(new Artist("Artist 01", "https://joanseculi.com/images/cds/artist01.jpg",
                "This is a description of the artist 01, this constains information about the genre, the members of the band and also it contains the history of the band.",
                cds01));

        //Artist 02

        List<Cd> cds02 = new ArrayList<>();
        cds02.add(cd14);
        cds02.add(cd15);
        cds02.add(cd16);
        cds02.add(cd17);
        artists.add(new Artist("Artist 02", "https://joanseculi.com/images/cds/artist04.jpg",
                "This is a description of the artist 02, this constains information about the genre, the members of the band and also it contains the history of the band",
                cds02));

        //Artist 03

//        CD cd20 = new CD("Name CD 20", "https://joanseculi.com/images/cds/cd20.jpg", "Name Band 22",
//                "This is a description of the band 15, this constains information about the genre, the members of the band and also it contains the history of the band.",
//                songs11);
//
//        CD cd24 = new CD("Name CD 24", "https://joanseculi.com/images/cds/cd24.jpg", "Name Band 22",
//                "This is a description of the band 15, this constains information about the genre, the members of the band and also it contains the history of the band.",
//                songs11);
        List<Cd> cds03 = new ArrayList<>();
        cds03.add(cd19);
        cds03.add(cd20);
        cds03.add(cd24);
        artists.add(new Artist("Artist 03", "https://joanseculi.com/images/cds/artist05.jpg",
                "This is a description of the artist 03, this constains information about the genre, the members of the band and also it contains the history of the band.",
                cds03));


        List<Cd> cds04 = new ArrayList<>();
        cds04.add(cd8);
        cds04.add(cd12);
        cds04.add(cd25);
        cds04.add(cd26);
        cds04.add(cd27);
        artists.add(new Artist("Artist 04", "https://joanseculi.com/images/cds/artist02.jpg",
                "This is a description of the artist 04, this constains information about the genre, the members of the band and also it contains the history of the band.",
                cds04));


        List<Cd> cds05 = new ArrayList<>();
        cds05.add(cd28);
        cds05.add(cd29);
        cds05.add(cd30);
        cds05.add(cd31);
        cds05.add(cd32);
        cds05.add(cd33);
        cds05.add(cd34);
        cds05.add(cd35);
        cds05.add(cd36);
        artists.add(new Artist("Artist 05", "https://joanseculi.com/images/cds/artist06.jpg",
                "This is a description of the artist 05, this constains information about the genre, the members of the band and also it contains the history of the band.",
                cds05));

        return artists;
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_artist_list, container, false);
        Context context = view.getContext();

        List<Artist> artists = createArtistData();

        RecyclerView recyclerView = view.findViewById(R.id.artist_recycler_view);

        ArtistAdapter adapter = new ArtistAdapter(context, artists);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));

        return view;
    }
}