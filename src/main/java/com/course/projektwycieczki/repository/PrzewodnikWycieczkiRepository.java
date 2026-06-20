package com.course.projektwycieczki.repository;

import com.course.projektwycieczki.model.PrzewodnikWycieczki;
import com.course.projektwycieczki.model.RodzajUmowyOPrace;

import java.util.ArrayList;
import java.util.List;

public class PrzewodnikWycieczkiRepository {
    private static List<PrzewodnikWycieczki> przewodnicy = new ArrayList<>(List.of(
            new PrzewodnikWycieczki("Anna", "Kowalska", "anna.kowalska@example.com", 123456789, 4000, RodzajUmowyOPrace.UMOWA_O_PRACE, 160, List.of("angielski", "niemiecki")),
            new PrzewodnikWycieczki("Jan", "Nowak", "jan.nowak@example.com", 987654321, 4200, RodzajUmowyOPrace.UMOWA_O_PRACE, 150, List.of("francuski")),
            new PrzewodnikWycieczki("Kasia", "Wiśniewska", "kasia.wisniewska@example.com", 111222333, 3900, RodzajUmowyOPrace.UMOWA_O_PRACE, 170, List.of("hiszpański", "angielski")),
            new PrzewodnikWycieczki("Marek", "Zieliński", "marek.zielinski@example.com", 444555666, 4100, RodzajUmowyOPrace.UMOWA_O_PRACE, 155, List.of("niemiecki")),
            new PrzewodnikWycieczki("Ola", "Lewandowska", "ola.lewandowska@example.com", 777888999, 4300, RodzajUmowyOPrace.UMOWA_O_PRACE, 165, List.of("włoski", "angielski"))
    ));

    public List<PrzewodnikWycieczki> findAll(){
        return przewodnicy;
    }
}
