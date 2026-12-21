package org.example.yousef_baker;

import javafx.beans.property.SimpleStringProperty;

public class Course {
    private final SimpleStringProperty courseId;
    private final SimpleStringProperty courseCapacity;
    private final SimpleStringProperty regionName;
    private final SimpleStringProperty mosqueName;
    private final SimpleStringProperty regimentId;
    private final SimpleStringProperty numberOfWeeks;
    private final SimpleStringProperty courseTime;
    private final SimpleStringProperty numberOfClassesPerWeek;
    private final SimpleStringProperty courseType;

    public Course(String courseId, String courseCapacity, String regionName, String mosqueName,
                  String regimentId, String numberOfWeeks, String courseTime,
                  String numberOfClassesPerWeek, String courseType) {
        this.courseId = new SimpleStringProperty(courseId);
        this.courseCapacity = new SimpleStringProperty(courseCapacity);
        this.regionName = new SimpleStringProperty(regionName);
        this.mosqueName = new SimpleStringProperty(mosqueName);
        this.regimentId = new SimpleStringProperty(regimentId);
        this.numberOfWeeks = new SimpleStringProperty(numberOfWeeks);
        this.courseTime = new SimpleStringProperty(courseTime);
        this.numberOfClassesPerWeek = new SimpleStringProperty(numberOfClassesPerWeek);
        this.courseType = new SimpleStringProperty(courseType);
    }

    public String getCourseId() { return courseId.get(); }
    public void setCourseId(String value) { courseId.set(value); }
    public SimpleStringProperty courseIdProperty() { return courseId; }

    public String getCourseCapacity() { return courseCapacity.get(); }
    public void setCourseCapacity(String value) { courseCapacity.set(value); }
    public SimpleStringProperty courseCapacityProperty() { return courseCapacity; }

    public String getRegionName() { return regionName.get(); }
    public void setRegionName(String value) { regionName.set(value); }
    public SimpleStringProperty regionNameProperty() { return regionName; }

    public String getMosqueName() { return mosqueName.get(); }
    public void setMosqueName(String value) { mosqueName.set(value); }
    public SimpleStringProperty mosqueNameProperty() { return mosqueName; }

    public String getRegimentId() { return regimentId.get(); }
    public void setRegimentId(String value) { regimentId.set(value); }
    public SimpleStringProperty regimentIdProperty() { return regimentId; }

    public String getNumberOfWeeks() { return numberOfWeeks.get(); }
    public void setNumberOfWeeks(String value) { numberOfWeeks.set(value); }
    public SimpleStringProperty numberOfWeeksProperty() { return numberOfWeeks; }

    public String getCourseTime() { return courseTime.get(); }
    public void setCourseTime(String value) { courseTime.set(value); }
    public SimpleStringProperty courseTimeProperty() { return courseTime; }

    public String getNumberOfClassesPerWeek() { return numberOfClassesPerWeek.get(); }
    public void setNumberOfClassesPerWeek(String value) { numberOfClassesPerWeek.set(value); }
    public SimpleStringProperty numberOfClassesPerWeekProperty() { return numberOfClassesPerWeek; }

    public String getCourseType() { return courseType.get(); }
    public void setCourseType(String value) { courseType.set(value); }
    public SimpleStringProperty courseTypeProperty() { return courseType; }


}


