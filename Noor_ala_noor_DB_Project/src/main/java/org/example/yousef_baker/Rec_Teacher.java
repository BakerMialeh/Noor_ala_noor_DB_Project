package org.example.yousef_baker;

public class Rec_Teacher {
    private int teacherId;
    private int recitationId;
    private int lessonNumber;

    public Rec_Teacher(int teacherId, int recitationId, int lessonNumber) {
        this.teacherId = teacherId;
        this.recitationId = recitationId;
        this.lessonNumber = lessonNumber;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public int getRecitationId() {
        return recitationId;
    }

    public int getLessonNumber() {
        return lessonNumber;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public void setRecitationId(int recitationId) {
        this.recitationId = recitationId;
    }

    public void setLessonNumber(int lessonNumber) {
        this.lessonNumber = lessonNumber;
    }
}

