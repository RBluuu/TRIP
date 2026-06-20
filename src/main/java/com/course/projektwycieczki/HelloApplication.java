package com.course.projektwycieczki;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1280, 800);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
/*
1. Dodaj jeszcze jeden przycisk w widoku hello-view.fxml
2. po nacisnieciu przycisku wyswietl tekst "lista wycieczek"
 */
/*
0. Dodaj przycisk ktory zabiera cie do home biew
1. Wyswietl liste wycieczek
1.1 Wyswietlic detale wybranej wycieczki*
2. Wyswietl liste klientow
2.1 Wyswietl klienta
3.Ekran kupna wycieczki (Wybieramy wycieczke, Wybieramy Klienta, Potwierdzamy (klikamy ok) i powinno sie stworzyc kupno wycieckzi
4. Lista klientow ktorzy kupili wycieczki + te wycieckzi
 */