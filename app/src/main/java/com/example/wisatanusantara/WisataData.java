package com.example.wisatanusantara;

import java.util.ArrayList;

public class WisataData {

    private static final String[] wisataNames = {
            "Bali",
            "Raja Ampat",
            "Gunung Bromo",
            "Labuan Bajo",
            "Kawah Ijen",
            "Danau Toba",
            "Candi Borobudur",
            "Pantai Kuta",
            "Pulau Komodo",
            "Malioboro"
    };

    private static final String[] wisataDescriptions = {
            "Pulau wisata terkenal di Indonesia.",
            "Surga bawah laut Papua.",
            "Gunung indah di Jawa Timur.",
            "Destinasi wisata NTT yang terkenal.",
            "Kawah dengan api biru yang unik.",
            "Danau terbesar di Indonesia.",
            "Candi Buddha terbesar di dunia.",
            "Pantai terkenal di Bali.",
            "Habitat asli komodo.",
            "Jalan wisata terkenal di Yogyakarta."
    };

    private static final int[] wisataImages = {
            R.drawable.bali,
            R.drawable.rajaampat,
            R.drawable.bromo,
            R.drawable.labuanbajo,
            R.drawable.ijen,
            R.drawable.danautoba,
            R.drawable.borobudur,
            R.drawable.pantaikuta,
            R.drawable.pulaukomodo,
            R.drawable.malioboro
    };

    public static ArrayList<Wisata> getListData() {
        ArrayList<Wisata> list = new ArrayList<>();

        for (int i = 0; i < wisataNames.length; i++) {
            Wisata wisata = new Wisata();
            wisata.setName(wisataNames[i]);
            wisata.setDescription(wisataDescriptions[i]);
            wisata.setPhoto(wisataImages[i]);
            list.add(wisata);
        }

        return list;
    }
}