package com.course.projektwycieczki.model;

public class ObslugaWycieczki {
    private final KlientZarejestrowany klientZarejestrowany;
    private final PracownikObslugi pracownikObslugi;

    public ObslugaWycieczki(KlientZarejestrowany klientZarejestrowany, PracownikObslugi pracownikObslugi) {
        this.klientZarejestrowany = klientZarejestrowany;
        this.pracownikObslugi = pracownikObslugi;
        pracownikObslugi.getObslugaWycieczek().add(this);
        klientZarejestrowany.getObslugaWycieczki().add(this);
        //info zwrotne
    }

    public KlientZarejestrowany getKlientZarejestrowany() {
        return klientZarejestrowany;
    }

    public PracownikObslugi getPracownikObslugi() {
        return pracownikObslugi;
    }

    @Override
    public String toString() {
        return "ObslugaWycieczki{" +
                "klientZarejestrowany=" + klientZarejestrowany +
                ", pracownikObslugi=" + pracownikObslugi +
                '}';
    }
}
