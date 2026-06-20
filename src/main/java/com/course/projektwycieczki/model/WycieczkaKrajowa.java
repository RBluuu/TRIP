package com.course.projektwycieczki.model;

import java.util.List;

public class WycieczkaKrajowa extends Wycieczka{
    private String miasto;

    public WycieczkaKrajowa(int numerID, String nazwaWycieczki, double cena, List<MotywWycieczki> motywWycieczki, int ocenaWycieczki, KartaInformacyjna kartaInformacyjna, String miasto) {
        super(numerID, nazwaWycieczki, cena, motywWycieczki, ocenaWycieczki, kartaInformacyjna);
        this.miasto = miasto;
    }

    public String getMiasto() {
        return miasto;
    }

    public void setMiasto(String miasto) {
        this.miasto = miasto;
    }

    @Override
    public String toString() {
        return "Krajowa{" +
                "miasto='" + miasto + '\'' +
                '}';
    }
}
