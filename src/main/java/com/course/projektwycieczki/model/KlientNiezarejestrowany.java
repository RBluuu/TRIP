package com.course.projektwycieczki.model;

public class KlientNiezarejestrowany extends Klient {
    public KlientNiezarejestrowany(String imie, String nazwisko, String email, int numerTelefonu) {
        super(imie, nazwisko, email, numerTelefonu);
    }

    @Override
    public String toString() {
        return "Niezarejestrowany{}";
    }
}
