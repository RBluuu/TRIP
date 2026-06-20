package com.course.projektwycieczki.model;

import java.util.List;

public class WycieczkaZagraniczna extends Wycieczka {
    private String kraj;
    private String rodzajSrodkaTransportu;

    public WycieczkaZagraniczna(int numerID, String nazwaWycieczki, double cena, List<MotywWycieczki> motywWycieczki, int ocenaWycieczki, KartaInformacyjna kartaInformacyjna, String kraj, String rodzajSrodkaTransportu) {
        super(numerID, nazwaWycieczki, cena, motywWycieczki, ocenaWycieczki, kartaInformacyjna);
        this.kraj = kraj;
        this.rodzajSrodkaTransportu = rodzajSrodkaTransportu;
    }

    public String getKraj() {
        return kraj;
    }

    public void setKraj(String kraj) {
        this.kraj = kraj;
    }

    public String getRodzajSrodkaTransportu() {
        return rodzajSrodkaTransportu;
    }

    public void setRodzajSrodkaTransportu(String rodzajSrodkaTransportu) {
        this.rodzajSrodkaTransportu = rodzajSrodkaTransportu;
    }

    @Override
    public String toString() {
        return "Zagraniczna{" +
                "kraj='" + kraj + '\'' +
                ", rodzajSrodkaTransportu='" + rodzajSrodkaTransportu + '\'' +
                '}';
    }
}
