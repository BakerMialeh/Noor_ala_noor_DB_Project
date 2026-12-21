package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;

public class Teacher {
    private final SimpleStringProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty email;
    private final SimpleStringProperty phone;
    private final SimpleStringProperty qualification;
    private final SimpleStringProperty courseId;
    private final SimpleStringProperty regimentId;

    public Teacher(String id, String name, String email, String phone,String courseId,String regimentId,String qualification) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
        this.qualification = new SimpleStringProperty(qualification);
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

    public String getPhone() { return phone.get(); }
    public void setPhone(String value) { phone.set(value); }
    public SimpleStringProperty phoneProperty() { return phone; }


    public String getQualification() { return qualification.get(); }
    public void setQualification(String value) { qualification.set(value); }
    public SimpleStringProperty qualificationProperty() { return qualification; }

    public String getCourseId() { return courseId.get(); }
    public void setCourseId(String value) { courseId.set(value); }
    public SimpleStringProperty courseIdProperty() { return courseId; }

    public String getRegimentId() { return regimentId.get(); }
    public void setRegimentId(String value) { regimentId.set(value); }
    public SimpleStringProperty regimentIdProperty() { return regimentId; }
}

