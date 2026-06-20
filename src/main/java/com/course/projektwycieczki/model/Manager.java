package com.course.projektwycieczki.model;

public class Manager extends Pracownik {
    private int premiaOstatniegoMiesiaca;

    public Manager(String imie, String nazwisko, String email, int numerTelefonu, int pensjaMinimalna, RodzajUmowyOPrace rodzajUmowy, int liczbaPrzeparacowanychGodzin, int premiaOstatniegoMiesiaca) {
        super(imie, nazwisko, email, numerTelefonu, pensjaMinimalna, rodzajUmowy, liczbaPrzeparacowanychGodzin);
        this.premiaOstatniegoMiesiaca = premiaOstatniegoMiesiaca;
    }

    public int getPremiaOstatniegoMiesiaca() {
        return premiaOstatniegoMiesiaca;
    }

    public void setPremiaOstatniegoMiesiaca(int premiaOstatniegoMiesiaca) {
        this.premiaOstatniegoMiesiaca = premiaOstatniegoMiesiaca;
    }

    @Override
    public String toString() {
        return "Menager{" +
                "premiaOstatniegoMiesiaca=" + premiaOstatniegoMiesiaca +
                '}';
    }
}
