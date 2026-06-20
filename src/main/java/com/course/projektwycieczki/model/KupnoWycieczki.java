package com.course.projektwycieczki.model;

import java.time.LocalDate;
import java.util.Objects;

//Obsluga Wycieczki (KlientZarejerstrowany)
public class KupnoWycieczki {
    //Zarejerstreoawny,Obsluga,Wycieczka po jednym  egzemplarzu

    private LocalDate dataWycieczkiOdKiedy;
    private LocalDate dataWycieczkiDoKiedy;
    private final Wycieczka wycieczka;
    private final Klient klient;
    private final PracownikObslugi pracownikObslugi;

    public KupnoWycieczki(LocalDate dataWycieczkiOdKiedy, LocalDate dataWycieczkiDoKiedy, Klient klient, Wycieczka wycieczka, PracownikObslugi pracownikObslugi, ObslugaWycieczki obslugaWycieczki) {
        this.dataWycieczkiOdKiedy = dataWycieczkiOdKiedy;
        this.dataWycieczkiDoKiedy = dataWycieczkiDoKiedy;
        this.klient = Objects.requireNonNull(klient, "Klient nie moze byc nigdy null");
        this.wycieczka = Objects.requireNonNull(wycieczka,"Wycieczka nie moze byc null");
        this.pracownikObslugi = Objects.requireNonNull(pracownikObslugi,"Pracownik obslugi nie moze byc null");
        klient.getWycieczki().add(this);
        wycieczka.getListaKupnaWycieczki().add(this);
        pracownikObslugi.getWycieczki().add(this);
    }

    public LocalDate getDataWycieczkiOdKiedyDoKiedy() {
        return dataWycieczkiOdKiedy;
    }

    public void setDataWycieczkiOdKiedyDoKiedy(LocalDate dataWycieczkiOdKiedyDoKiedy) {
        this.dataWycieczkiOdKiedy = dataWycieczkiOdKiedyDoKiedy;
    }

    public Wycieczka getWycieczka() {
        return wycieczka;
    }


    public Klient getKlientZarejestrowany() {
        return klient;
    }


    public LocalDate getDataWycieczkiOdKiedy() {
        return dataWycieczkiOdKiedy;
    }

    public void setDataWycieczkiOdKiedy(LocalDate dataWycieczkiOdKiedy) {
        this.dataWycieczkiOdKiedy = dataWycieczkiOdKiedy;
    }

    public LocalDate getDataWycieczkiDoKiedy() {
        return dataWycieczkiDoKiedy;
    }

    public void setDataWycieczkiDoKiedy(LocalDate dataWycieczkiDoKiedy) {
        this.dataWycieczkiDoKiedy = dataWycieczkiDoKiedy;
    }

    /*public com.java.course.com.projektwycieczka.model.Klient getKlient() {
        return klient;
    }

     */

    public PracownikObslugi getPracownikObslugi() {
        return pracownikObslugi;
    }

    @Override
    public String toString() {
        return "KupnoWycieczki{" +
                "dataWycieczkiOdKiedyDoKiedy=" + dataWycieczkiOdKiedy +
                ", wycieczka=" + wycieczka +
                ", klient=" + klient +
                ", pracownikObslugi=" + pracownikObslugi +
                '}';
    }
}
