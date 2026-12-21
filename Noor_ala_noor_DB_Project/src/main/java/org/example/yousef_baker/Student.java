package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;

public class Student {
    private final SimpleStringProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty email;
    private final SimpleStringProperty address;
    private final SimpleStringProperty recitation;
    private final SimpleStringProperty grade;
    private final SimpleStringProperty presence;
    private final SimpleStringProperty courseId;
    private final SimpleStringProperty regimentId;

    public Student(String id, String name, String address, String email ,String recitation,String grade,String presence,String courseId,String regimentId) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.address = new SimpleStringProperty(address);
        this.recitation = new SimpleStringProperty(recitation);
        this.grade = new SimpleStringProperty(grade);
        this.presence = new SimpleStringProperty(presence);
        this.courseId = new SimpleStringProperty(courseId);
        this.regimentId = new SimpleStringProperty(regimentId);
    }

    public String getId() { return id.get(); }
    public void setId(String value) { id.set(value); }
    public SimpleStringProperty idProperty() { return id; }

    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value); }
    public SimpleStringProperty nameProperty() { return name; }

    public String getEmail() { return email.get(); }
    public void setEmail(String value) { email.set(value); }
    public SimpleStringProperty emailProperty() { return email; }

    public String getAddress() { return address.get(); }
    public void setAddress(String value) { address.set(value); }
    public SimpleStringProperty addressProperty() { return address; }

    public String getRecitation() { return recitation.get(); }
    public void setRecitation(String value) { recitation.set(value); }
    public SimpleStringProperty recitationProperty() { return recitation; }

    public String getGrade() { return grade.get(); }
    public void setGrade(String value) { grade.set(value); }
    public SimpleStringProperty gradeProperty() { return grade; }

    public String getPresence() { return presence.get(); }
    public void setPresence(String value) { presence.set(value); }
    public SimpleStringProperty presenceProperty() { return presence; }

    public String getCourseId() { return courseId.get(); }
    public void setCourseId(String value) { courseId.set(value); }
    public SimpleStringProperty courseIdProperty() { return courseId; }

    public String getRegimentId() { return regimentId.get(); }
    public void setRegimentId(String value) { regimentId.set(value); }
    public SimpleStringProperty regimentIdProperty() { return regimentId; }
}
