package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Regiment {
    private final SimpleStringProperty regimentsId;
    private final SimpleStringProperty numberOfLessons;

    public Regiment(String regimentsId, String numberOfLessons) {
        this.regimentsId = new SimpleStringProperty(regimentsId);
        this.numberOfLessons = new SimpleStringProperty(numberOfLessons);
    }

    public String getRegimentsId() {
        return regimentsId.get();
    }

    public void setRegimentsId(String value) {
        regimentsId.set(value);
    }

    public String getNumberOfLessons() {
        return numberOfLessons.get();
    }

    public void setNumberOfLessons(String value) {
        numberOfLessons.set(value);
    }

    public SimpleStringProperty regimentsIdProperty() {
        return regimentsId;
    }

    public SimpleStringProperty numberOfLessonsProperty() {
        return numberOfLessons;
    }
}
