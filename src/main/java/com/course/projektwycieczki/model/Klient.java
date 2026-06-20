package com.course.projektwycieczki.model;

import java.util.ArrayList;
import java.util.List;
//abstract
public abstract class Klient extends Osoba{
    private List<KupnoWycieczki> wycieczki;

    public Klient(String imie, String nazwisko, String email, int numerTelefonu) {
        super(imie, nazwisko, email, numerTelefonu);
        this.wycieczki = new ArrayList<>();
    }

    //Dodanie i usunięcie klienta zarejestrowanego
    public static List<KlientZarejestrowany> dodawanieIUsuwanieKlientaZarejestrowanego(List<KlientZarejestrowany> listaKlientow, KlientZarejestrowany klient, String rodzajOperacji) {
        if (rodzajOperacji.equalsIgnoreCase("dodaj")) {
            if (listaKlientow.equals(klient)) {
                System.out.println("Klient już istnieje na liście.");
            } else {
                listaKlientow.add(klient);
                System.out.println("Klient został dodany.");
            }
        } else if (rodzajOperacji.equalsIgnoreCase("usun")) {
            if (listaKlientow.remove(klient)) {
                System.out.println("Klient został usunięty.");
            }
        }
        return listaKlientow;
    }



    public List<KupnoWycieczki> getWycieczki() {
        return wycieczki;
    }

    public void setWycieczki(List<KupnoWycieczki> wycieczki) {
        this.wycieczki = wycieczki;
    }

    @Override
    public String toString() {
        return "Klient{" +
                "wycieczki=" + wycieczki +
                '}';
    }
}
