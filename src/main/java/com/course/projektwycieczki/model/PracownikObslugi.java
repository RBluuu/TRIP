package com.course.projektwycieczki.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PracownikObslugi extends Pracownik {
    private int rankingPracownikow; //1.Kowalski,2 Nowak ---> Map<Integer,Pracownik>
    private Map<PrzewodnikWycieczki, Integer> ranking = new HashMap<>();
    private List<KupnoWycieczki> wycieczki;
    private List<ObslugaWycieczki> obslugaWycieczek;

    public PracownikObslugi(String imie, String nazwisko, String email, int numerTelefonu, int pensjaMinimalna, RodzajUmowyOPrace rodzajUmowy, int liczbaPrzeparacowanychGodzin, int rankingPracownikow) {
        super(imie, nazwisko, email, numerTelefonu, pensjaMinimalna, rodzajUmowy, liczbaPrzeparacowanychGodzin);
        this.rankingPracownikow = rankingPracownikow;
        this.wycieczki = new ArrayList<>();
        this.obslugaWycieczek = new ArrayList<>();
    }

    public Map<PrzewodnikWycieczki, Integer> dodajDoRankingu(PrzewodnikWycieczki przewodnik, int ocena) {
        if (ocena < 1 || ocena > 5) {
            throw new IllegalArgumentException("Ocena musi być w zakresie 1-5.");
        }
        ranking.put(przewodnik, ocena);
        return ranking;
    }

    public List<ObslugaWycieczki> getObslugaWycieczek() {
        return obslugaWycieczek;
    }

    public void setObslugaWycieczek(List<ObslugaWycieczki> obslugaWycieczek) {
        this.obslugaWycieczek = obslugaWycieczek;
    }

    public Map<PrzewodnikWycieczki, Integer> getRanking() {
        return ranking;
    }

    public void setRanking(Map<PrzewodnikWycieczki, Integer> ranking) {
        this.ranking = ranking;
    }

    public List<KupnoWycieczki> getWycieczki() {
        return wycieczki;
    }

    public void setWycieczki(List<KupnoWycieczki> wycieczki) {
        this.wycieczki = wycieczki;
    }

    public int getRankingPracownikow() {
        return rankingPracownikow;
    }

    public void setRankingPracownikow(int rankingPracownikow) {
        this.rankingPracownikow = rankingPracownikow;
    }

    @Override
    public String toString() {
        return "Obsluga{" +
                "rankingPracownikow=" + rankingPracownikow +
                '}';
    }
}
