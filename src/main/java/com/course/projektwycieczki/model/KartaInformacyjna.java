package com.course.projektwycieczki.model;

public class KartaInformacyjna {
    private String informacje;
    private String ograniczenia;
    private String uwagi;
    private Wycieczka wycieczka;
    //wycieczka

    public KartaInformacyjna(String informacje, String ograniczenia, String uwagi) {
        this.informacje = informacje;
        this.ograniczenia = ograniczenia;
        this.uwagi = uwagi;
    }

    public Wycieczka getWycieczka() {
        return wycieczka;
    }

    public void setWycieczka(Wycieczka wycieczka) {
        this.wycieczka = wycieczka;
    }

    public String getInformacje() {
        return informacje;
    }

    public void setInformacje(String informacje) {
        this.informacje = informacje;
    }

    public String getOgraniczenia() {
        return ograniczenia;
    }

    public void setOgraniczenia(String ograniczenia) {
        this.ograniczenia = ograniczenia;
    }

    public String getUwagi() {
        return uwagi;
    }

    public void setUwagi(String uwagi) {
        this.uwagi = uwagi;
    }

    @Override
    public String toString() {
        return "KartaInformacyjna{" +
                "informacje='" + informacje + '\'' +
                ", ograniczenia='" + ograniczenia + '\'' +
                ", uwagi='" + uwagi + '\'' +
                '}';
    }

}
