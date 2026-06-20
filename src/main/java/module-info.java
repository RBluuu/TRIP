module com.course.projektwycieczki {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.course.projektwycieczki to javafx.fxml;
    exports com.course.projektwycieczki;
    exports com.course.projektwycieczki.controller;
    opens com.course.projektwycieczki.controller to javafx.fxml;

    opens com.course.projektwycieczki.model to javafx.base;
}