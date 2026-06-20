package com.course.projektwycieczki.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Wycieczka {
    private int numerID;
    private String nazwaWycieczki;
    private double cena;
    private List<MotywWycieczki> motywWycieczki;
    private int ocenaWycieczki;
    private KartaInformacyjna kartaInformacyjna;
    private List<KupnoWycieczki> listaKupnaWycieczki;
    private List<PrzewodnikWycieczki> przewodnicy;

    public Wycieczka(int numerID, String nazwaWycieczki, double cena, List<MotywWycieczki> motywWycieczki, int ocenaWycieczki, KartaInformacyjna kartaInformacyjna) {
        this.numerID = numerID;
        this.nazwaWycieczki = nazwaWycieczki;
        this.cena = cena;
        this.motywWycieczki = motywWycieczki;
        this.ocenaWycieczki = ocenaWycieczki;
        this.kartaInformacyjna = kartaInformacyjna;
        this.listaKupnaWycieczki = new ArrayList<>();
        this.przewodnicy = new ArrayList<>();
    }

    public void dodajPrzewodnikaDoWycieczki(PrzewodnikWycieczki przewodnik) {
        this.przewodnicy.add(przewodnik);
        przewodnik.getWycieczki().add(this);
    }

    public List<PrzewodnikWycieczki> getPrzewodnicy() {
        return przewodnicy;
    }

    public void setPrzewodnicy(List<PrzewodnikWycieczki> przewodnicy) {
        this.przewodnicy = przewodnicy;
    }

    public KartaInformacyjna getKartaInformacyjna() {
        return kartaInformacyjna;
    }

    public void setKartaInformacyjna(KartaInformacyjna kartaInformacyjna) {
        this.kartaInformacyjna = kartaInformacyjna;
    }

    public List<MotywWycieczki> getMotywWycieczki() {
        return motywWycieczki;
    }

    public void setMotywWycieczki(List<MotywWycieczki> motywWycieczki) {
        this.motywWycieczki = motywWycieczki;
    }

    public List<KupnoWycieczki> getListaKupnaWycieczki() {
        return listaKupnaWycieczki;
    }

    public void setListaKupnaWycieczki(List<KupnoWycieczki> listaKupnaWycieczki) {
        this.listaKupnaWycieczki = listaKupnaWycieczki;
    }

    public int getNumerID() {
        return numerID;
    }

    public void setNumerID(int numerID) {
        this.numerID = numerID;
    }

    public String getNazwaWycieczki() {
        return nazwaWycieczki;
    }

    public void setNazwaWycieczki(String nazwaWycieczki) {
        this.nazwaWycieczki = nazwaWycieczki;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public List<MotywWycieczki> getMotyw() {
        return motywWycieczki;
    }

    public void setMotyw(List<MotywWycieczki> motywWycieczki) {
        this.motywWycieczki = motywWycieczki;
    }

    public int getOcenaWycieczki() {
        return ocenaWycieczki;
    }

    public void setOcenaWycieczki(int ocenaWycieczki) {
        this.ocenaWycieczki = ocenaWycieczki;
    }

    @Override
    public String toString() {
        return "Wycieczka{" +
                "numerID=" + numerID +
                ", nazwaWycieczki='" + nazwaWycieczki + '\'' +
                ", cena=" + cena +
                ", motyw=" + motywWycieczki +
                ", ocenaWycieczki=" + ocenaWycieczki +
                ", kartaInformacyjna=" + kartaInformacyjna +
                '}';
    }
}
