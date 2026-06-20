package com.course.projektwycieczki.model;

import java.util.ArrayList;
import java.util.List;

public class PrzewodnikWycieczki extends Pracownik {
    private List<String> listaJezykowObcych;
    private List<Wycieczka> wycieczki;

    public PrzewodnikWycieczki(String imie, String nazwisko, String email, int numerTelefonu, int pensjaMinimalna, RodzajUmowyOPrace rodzajUmowy, int liczbaPrzeparacowanychGodzin, List<String> listaJezykowObcych) {
        super(imie, nazwisko, email, numerTelefonu, pensjaMinimalna, rodzajUmowy, liczbaPrzeparacowanychGodzin);
        this.listaJezykowObcych = listaJezykowObcych;
        this.wycieczki = new ArrayList<>();
    }

    public List<Wycieczka> getWycieczki() {
        return wycieczki;
    }

    public void setWycieczki(List<Wycieczka> wycieczki) {
        this.wycieczki = wycieczki;
    }

    public List<String> getListaJezykowObcych() {
        return listaJezykowObcych;
    }

    public void setListaJezykowObcych(List<String> listaJezykowObcych) {
        this.listaJezykowObcych = listaJezykowObcych;
    }

    @Override
    public String toString() {
        return "PrzewodnikWycieczki{" +
                "listaJezykowObcych=" + listaJezykowObcych +
                ", wycieczka=" + wycieczki +
                '}';
    }
}
