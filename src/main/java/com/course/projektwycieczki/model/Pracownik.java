package com.course.projektwycieczki.model;


public abstract class Pracownik extends Osoba{
    private int pensjaMinimalna;
    private RodzajUmowyOPrace rodzajUmowy;
    private int liczbaPrzeparacowanychGodzin;

    public Pracownik(String imie, String nazwisko) {
        super(imie, nazwisko);
    }

    public Pracownik(String imie, String nazwisko, String email, int numerTelefonu, int pensjaMinimalna, RodzajUmowyOPrace rodzajUmowy, int liczbaPrzeparacowanychGodzin) {
        super(imie, nazwisko, email, numerTelefonu);
        this.pensjaMinimalna = pensjaMinimalna;
        this.rodzajUmowy = rodzajUmowy;
        this.liczbaPrzeparacowanychGodzin = liczbaPrzeparacowanychGodzin;
    }

    public Pracownik(String imie, String nazwisko, String email, int numerTelefonu, int pensjaMinimalna, int liczbaPrzeparacowanychGodzin) {
    }


    public int getPensjaMinimalna() {
        return pensjaMinimalna;
    }

    public RodzajUmowyOPrace getRodzajUmowy() {
        return rodzajUmowy;
    }

    public void setRodzajUmowy(RodzajUmowyOPrace rodzajUmowy) {
        this.rodzajUmowy = rodzajUmowy;
    }

    public void setPensjaMinimalna(int pensjaMinimalna) {
        this.pensjaMinimalna = pensjaMinimalna;
    }

    public int getLiczbaPrzeparacowanychGodzin() {
        return liczbaPrzeparacowanychGodzin;
    }

    public void setLiczbaPrzeparacowanychGodzin(int liczbaPrzeparacowanychGodzin) {
        this.liczbaPrzeparacowanychGodzin = liczbaPrzeparacowanychGodzin;
    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "pensjaMinimalna=" + pensjaMinimalna +
                ", rodzajUmowy=" + rodzajUmowy +
                ", liczbaPrzeparacowanychGodzin=" + liczbaPrzeparacowanychGodzin +
                '}';
    }
}
