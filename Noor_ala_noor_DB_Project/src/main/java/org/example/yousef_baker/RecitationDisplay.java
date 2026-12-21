package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;

public class RecitationDisplay {
    private final SimpleStringProperty rec;
    private final SimpleStringProperty part;
    private final SimpleStringProperty grade;
    private final SimpleStringProperty presence;

    public RecitationDisplay( String rec, String part, String grade, String presence) {
        this.rec = new SimpleStringProperty(rec);
        this.part = new SimpleStringProperty(part);
        this.grade = new SimpleStringProperty(grade);
        this.presence = new SimpleStringProperty(presence);
    }







    public String getRec() {
        return rec.get();
    }

    public void setRec(String value) {
        rec.set(value);
    }

    public SimpleStringProperty recProperty() {
        return rec;
    }

    public String getPart() {
        return part.get();
    }

    public void setPart(String value) {
        part.set(value);
    }

    public SimpleStringProperty partProperty() {
        return part;
    }

    public String getGrade() {
        return grade.get();
    }

    public void setGrade(String value) {
        grade.set(value);
    }

    public SimpleStringProperty gradeProperty() {
        return grade;
    }

    public String getPresence() {
        return presence.get();
    }

    public void setPresence(String value) {
        presence.set(value);
    }

    public SimpleStringProperty presenceProperty() {
        return presence;
    }
}
