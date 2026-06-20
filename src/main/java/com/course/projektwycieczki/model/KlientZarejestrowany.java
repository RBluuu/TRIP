package com.course.projektwycieczki.model;

import java.util.ArrayList;
import java.util.List;

public class KlientZarejestrowany extends Klient {
    private int numerID;
    private List<ObslugaWycieczki> obslugaWycieczki;

    public KlientZarejestrowany(String imie, String nazwisko, String email, int numerTelefonu, int numerID) {
        super(imie, nazwisko, email, numerTelefonu);
        this.numerID = numerID;
        this.obslugaWycieczki = new ArrayList<>();
    }

    public List<ObslugaWycieczki> getObslugaWycieczki() {
        return obslugaWycieczki;
    }

    public void setObslugaWycieczki(List<ObslugaWycieczki> obslugaWycieczki) {
        this.obslugaWycieczki = obslugaWycieczki;
    }

    public int getNumerID() {
        return numerID;
    }

    public void setNumerID(int numerID) {
        this.numerID = numerID;
    }


    @Override
    public String toString() {
        return "Zarejestrowany{" +
                "numerID='" + numerID + '\'' +
                '}';
    }
}
