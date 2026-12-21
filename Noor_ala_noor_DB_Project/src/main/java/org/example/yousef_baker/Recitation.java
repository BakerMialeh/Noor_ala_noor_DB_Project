package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;

public class Recitation {
    private final SimpleStringProperty recitationId;
    private final SimpleStringProperty type;
    private final SimpleStringProperty verseBegin;
    private final SimpleStringProperty verseEnd;
    private final SimpleStringProperty surahName;
    private final SimpleStringProperty partName;

    public Recitation(String recitationId, String type, String verseBegin, String verseEnd, String surahName, String partName) {
        this.recitationId = new SimpleStringProperty(recitationId);
        this.type = new SimpleStringProperty(type);
        this.verseBegin = new SimpleStringProperty(verseBegin);
        this.verseEnd = new SimpleStringProperty(verseEnd);
        this.surahName = new SimpleStringProperty(surahName);
        this.partName = new SimpleStringProperty(partName);
    }

    public String getRecitationId() {
        return recitationId.get();
    }

    public void setRecitationId(String value) {
        recitationId.set(value);
    }

    public String getType() {
        return type.get();
    }

    public void setType(String value) {
        type.set(value);
    }

    public String getVerseBegin() {
        return verseBegin.get();
    }

    public void setVerseBegin(String value) {
        verseBegin.set(value);
    }

    public String getVerseEnd() {
        return verseEnd.get();
    }

    public void setVerseEnd(String value) {
        verseEnd.set(value);
    }

    public String getSurahName() {
        return surahName.get();
    }

    public void setSurahName(String value) {
        surahName.set(value);
    }

    public String getPartName() {
        return partName.get();
    }

    public void setPartName(String value) {
        partName.set(value);
    }

    public SimpleStringProperty recitationIdProperty() {
        return recitationId;
    }

    public SimpleStringProperty typeProperty() {
        return type;
    }

    public SimpleStringProperty verseBeginProperty() {
        return verseBegin;
    }

    public SimpleStringProperty verseEndProperty() {
        return verseEnd;
    }

    public SimpleStringProperty surahNameProperty() {
        return surahName;
    }

    public SimpleStringProperty partNameProperty() {
        return partName;
    }
}
