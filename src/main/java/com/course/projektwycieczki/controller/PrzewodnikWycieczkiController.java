package com.course.projektwycieczki.controller;

import com.course.projektwycieczki.model.PrzewodnikWycieczki;
import com.course.projektwycieczki.repository.PrzewodnikWycieczkiRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class PrzewodnikWycieczkiController {

    @FXML private TableView<PrzewodnikWycieczki> tableView;
    @FXML private TableColumn<PrzewodnikWycieczki, String> imieColumn;
    @FXML
    private TableColumn<PrzewodnikWycieczki, String> nazwiskoColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, String> emailColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, Integer> telefonColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, Integer> pensjaColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, String> umowaColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, Integer> godzinyColumn;
    @FXML private TableColumn<PrzewodnikWycieczki, String> jezykiColumn;
    private  PrzewodnikWycieczkiRepository przewodnikWycieczkiRepository;

    public PrzewodnikWycieczkiController() {
        this.przewodnikWycieczkiRepository = new PrzewodnikWycieczkiRepository();
    }

    public void initialize() {
        imieColumn.setCellValueFactory(new PropertyValueFactory<>("imie"));
        nazwiskoColumn.setCellValueFactory(new PropertyValueFactory<>("nazwisko"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        telefonColumn.setCellValueFactory(new PropertyValueFactory<>("numerTelefonu"));
        pensjaColumn.setCellValueFactory(new PropertyValueFactory<>("pensjaMinimalna"));
        umowaColumn.setCellValueFactory(new PropertyValueFactory<>(/* maybe you expose it as a String */ "rodzajUmowy"));
        godzinyColumn.setCellValueFactory(new PropertyValueFactory<>("liczbaPrzeparacowanychGodzin"));
        jezykiColumn.setCellValueFactory(cellData -> {
            List<String> jezyki = cellData.getValue().getListaJezykowObcych();
            return new SimpleStringProperty(String.join(", ", jezyki));
        });

        tableView.setItems(FXCollections.observableArrayList(przewodnikWycieczkiRepository.findAll()));
    }


}
