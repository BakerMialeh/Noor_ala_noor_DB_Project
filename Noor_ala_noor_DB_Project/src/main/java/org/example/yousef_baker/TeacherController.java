package org.example.yousef_baker;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;


import javafx.scene.image.ImageView;
import javafx.util.Pair;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.swing.JRViewer;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.URL;
import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;
import java.util.List;

import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

import static org.example.yousef_baker.LogIn.S;
import static org.example.yousef_baker.LogIn.tech;

public class TeacherController  {
    @FXML
    private Pane addStudent;

    @FXML
    private Pane changePassword;

    @FXML
    private Pane homeTeacher;

    @FXML
    private Pane addRecitation;

    ObservableList<Course> courseList = FXCollections.observableArrayList();
    ObservableList<Regiment> regimentList = FXCollections.observableArrayList();
    ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    private Pane viewCourse;

    @FXML
    private Pane viewStudent;
    @FXML
    private Pane logOut;
    @FXML
    private PieChart pieChart;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private Text teacherName;
    @FXML
    private ImageView selectedImage1;
    @FXML
    private Pane certificantPane;
    @FXML
    private Text dynamicCourse;

    @FXML
    private Text dynamicRegiment;

    @FXML
    private Text dynamicStudent;
    @FXML
    private TableColumn<Course, String> courseClassesColumn;

    @FXML
    private TableColumn<Course, Void> courseAddDelete;

    @FXML
    private TableColumn<Course, String> courseCapacityColumn;

    @FXML
    private TableColumn<Course, String> courseidCol;

    @FXML
    private TableColumn<Course, String> courseMosqueColum;

    @FXML
    private TableColumn<Course, String> courseNumberWeeks;

    @FXML
    private TableColumn<Course, String> courseRegimentColumn;

    @FXML
    private TableColumn<Course, String> courseTimeColumn;

    @FXML
    private TableColumn<Course, String> courseTypeColumn;

    @FXML
    private TableColumn<Course, String> courseregionColumn;

    @FXML
    private TableView<Student> stuViews;

    @FXML
    private TableColumn<Student, String> studentAddressColumn;

    @FXML
    private TableColumn<Student, String> studentEmailColumn;

    @FXML
    private TableColumn<Student, String> studentIdColumn;

    @FXML
    private TableColumn<Student, String> studentNameColumn;

    @FXML
    private TableColumn<Student, String> recitationColumn;

    @FXML
    private TableColumn<Student, String> gradeColumn;

    @FXML
    private TableColumn<Student, String> presenceColumn;

    @FXML
    private TableColumn<Student, String> courseIdColumn;

    @FXML
    private TableColumn<Student, String> regimentIdColumn;

    @FXML
    private TableColumn<Student, Void> addDelete;

    @FXML
    private TextField searchStudent;

    @FXML
    private TextField searchCourse;

    @FXML
    private TableView<Course> courseView;

    @FXML
    private TextField currentPass;

    @FXML
    private TextField newPass;

    @FXML
    private TextField recitationIdField;

    @FXML
    private TextField recitationTypeField;

    @FXML
    private TextField verseBeginField;

    @FXML
    private TextField verseEndField;

    @FXML
    private TextField partNameField;

    @FXML
    private TextField surahNameField;

    @FXML
    private TableColumn<Recitation, Void> delRec;

    @FXML
    private TableColumn<Recitation, String> idRec;

    @FXML
    private TableColumn<Recitation, String> typeRec;

    @FXML
    private TableColumn<Recitation, String> partRec;

    @FXML
    private TableColumn<Recitation, String>  recitationRec;

    private Course selectedCourseForRecitation;

    @FXML
    private Pane viewRec;

    @FXML
    private TextField searchRecitation;

    @FXML
    private TableView<Recitation> recViews;

    @FXML
    private VBox cardContainer;

    private AudioClip clickSound2 = new AudioClip(getClass().getResource("/sounds/Duaa.mp4").toString());

    @FXML
    private ScrollPane scrollPane;

    public String x;

    @FXML
    private AnchorPane scrollContent;
    private ObservableList<Recitation> recitationList = FXCollections.observableArrayList();

    @FXML
    private TextField studentIDToConfirm;

    public static String y;

    @FXML
    private TextField updateCity;
    @FXML
    private TextField updateCountry;
    @FXML
    private TextField updateStreet;
    @FXML
    private DatePicker updateDateOfBirth;
    @FXML
    private TextField updateEmail;
    @FXML
    private TextField updateID;
    @FXML
    private TextField updateName;
    @FXML
    private Pane updatePane;
    @FXML
    private TextField updatePhoneNumber;
    @FXML
    private DatePicker updateRegisterationDate;





    public void initialize() {
        clickSound2.play();
        refreshHome();}
    public int countCourses() {
        if (courseList == null) return 0;
        return courseList.size();
    }

    public int countRegiment() {
        if (regimentList == null) return 0;
        return regimentList.size();
    }

    public int countStudents() {
        if (studentList == null) return 0;
        return studentList.size();
    }

    void setAllFalse() {
        homeTeacher.setVisible(false);
        addStudent.setVisible(false);
        viewStudent.setVisible(false);
        viewCourse.setVisible(false);
        changePassword.setVisible(false);
        logOut.setVisible(false);
        certificantPane.setVisible(false);
        addRecitation.setVisible(false);
        viewRec.setVisible(false);
        scrollPane.setVisible(false);
        updatePane.setVisible(false);
    }
    @FXML
    public void onHomeClick(MouseEvent mouseEvent) {
        setAllFalse();
        homeTeacher.setVisible(true);

    }
    public void data(String x , File userPhoto ) {
        System.out.println(x);
        teacherName.setText(x);
        if (userPhoto != null) {
            selectedImage1.setImage(new javafx.scene.image.Image(userPhoto.toURI().toString()));
        }

    }

    public void onAddStudent(MouseEvent mouseEvent) {
        setAllFalse();
        addStudent.setVisible(true);
    }

    public void onViewStudent(MouseEvent mouseEvent) {
        setAllFalse();
        viewStudent.setVisible(true);
    }

    public void onViewCourse(MouseEvent mouseEvent) {
        setAllFalse();
        viewCourse.setVisible(true);
    }

    public void onChangePassword(MouseEvent mouseEvent) {
        setAllFalse();
        changePassword.setVisible(true);
    }

    public void onLogOut(MouseEvent mouseEvent) {
        setAllFalse();
        logOut.setVisible(true);
    }

    public void dataTeacher(String x  , File photo) {
        System.out.println(x);
        teacherName.setText(x);
        if (photo != null) {
            selectedImage1.setImage(new javafx.scene.image.Image(photo.toURI().toString()));
        }
    }

    @FXML
    void onCertificates(MouseEvent event) {
          setAllFalse();
          certificantPane.setVisible(true);
    }



    private void animateCountUp(Text textNode, int target) {
        int duration = 3500; // milliseconds
        int frames = 120;    // smoother animation frames
        int interval = duration / frames;

        Timeline timeline = new Timeline();

        for (int i = 0; i <= frames; i++) {
            final int currentFrame = i;
            KeyFrame keyFrame = new KeyFrame(
                    Duration.millis(currentFrame * interval),
                    e -> {
                        double t = currentFrame / (double) frames;
                        double easedProgress = 1 - Math.pow(1 - t, 3); // easeOutCubic easing
                        int value = (int) (easedProgress * target);
                        textNode.setText(String.valueOf(value));
                    }
            );
            timeline.getKeyFrames().add(keyFrame);
        }
        timeline.play();
    }

    public void loadCourseCapacitiesIntoBarChart(BarChart<String, Number> barChart) {
        List<Course> courses = getAllCoursesFromDatabase();
        Platform.runLater(() -> {
            Node title = barChart.lookup(".chart-title");
            if (title instanceof Text text) {
                text.setFill(Color.valueOf("#ffffe5")); // or any other color
            }
        });

        barChart.setAnimated(false);
        barChart.getData().clear();

        CategoryAxis xAxis = (CategoryAxis) barChart.getXAxis();
        NumberAxis yAxis = (NumberAxis) barChart.getYAxis();

        barChart.setTitle("Course Capacities");
        xAxis.setLabel("Course ID");
        yAxis.setLabel("Capacity");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Course Capacities");

        for (Course course : courses) {
            try {
                int capacity = Integer.parseInt(course.getCourseCapacity());
                XYChart.Data<String, Number> data = new XYChart.Data<>(course.getCourseId(), capacity);
                series.getData().add(data);

                // Apply style once node is added
                data.nodeProperty().addListener((obs, oldNode, newNode) -> {
                    if (newNode != null) {
                        newNode.setStyle("-fx-bar-fill: #ffffe5;");
                    }
                });

                Platform.runLater(() -> {
                    // Change axis label colors
                    Node xAxisLabel = barChart.lookup(".x-axis .axis-label");
                    if (xAxisLabel instanceof Text xLabel) {
                        xLabel.setFill(Color.valueOf("#ffffe5"));
                    }

                    Node yAxisLabel = barChart.lookup(".y-axis .axis-label");
                    if (yAxisLabel instanceof Text yLabel) {
                        yLabel.setFill(Color.valueOf("#ffffe5"));
                    }

                    // Change tick label colors
                    Set<Node> xTicks = barChart.lookupAll(".x-axis .tick-label");
                    for (Node tick : xTicks) {
                        if (tick instanceof Text text) {
                            text.setFill(Color.valueOf("#ffffe5"));
                        }
                    }

                    Set<Node> yTicks = barChart.lookupAll(".y-axis .tick-label");
                    for (Node tick : yTicks) {
                        if (tick instanceof Text text) {
                            text.setFill(Color.valueOf("#ffffe5"));
                        }
                    }
                });


            } catch (NumberFormatException e) {
                System.out.println("Invalid capacity for course ID: " + course.getCourseId());
            }
        }

        barChart.getData().add(series);

        // Optional: remove chart background
        barChart.setStyle("-fx-background-color: transparent;");
        barChart.lookup(".chart-plot-background").setStyle("-fx-background-color: transparent;");
    }

    public void loadCourseDataFromDatabase() {
        courseList.clear();
        courseidCol.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        courseCapacityColumn.setCellValueFactory(new PropertyValueFactory<>("courseCapacity"));
        courseregionColumn.setCellValueFactory(new PropertyValueFactory<>("regionName"));  // regionName as is
        courseMosqueColum.setCellValueFactory(new PropertyValueFactory<>("mosqueName"));    // mosqueName as is
        courseRegimentColumn.setCellValueFactory(new PropertyValueFactory<>("regimentId"));
        courseNumberWeeks.setCellValueFactory(new PropertyValueFactory<>("numberOfWeeks"));
        courseTimeColumn.setCellValueFactory(new PropertyValueFactory<>("courseTime"));
        courseClassesColumn.setCellValueFactory(new PropertyValueFactory<>("numberOfClassesPerWeek"));
        courseTypeColumn.setCellValueFactory(new PropertyValueFactory<>("courseType"));


        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");

            String query = """
                    SELECT
                        c.courseid,
                        c.coursecapacity,
                        c.regionname,
                        c.mosquename,
                        c.regimentid,
                        c.numberofweeks,
                        c.coursetime,
                        c.numberofclassesperweek,
                        c.coursetype
                    FROM course c
                    JOIN teacher t ON c.courseid = t.courseid
                    WHERE t.teacherid = ?
        """;

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(x));  // pass the teacher ID here
            ResultSet resultSet = statement.executeQuery();


            while (resultSet.next()) {
                String courseId = resultSet.getString("courseid");
                String capacity = resultSet.getString("coursecapacity");
                String regionName = resultSet.getString("regionname");       // direct
                String mosqueName = resultSet.getString("mosquename");       // direct
                String regiment = resultSet.getString("regimentid");
                String weeks = resultSet.getString("numberofweeks");
                String time = resultSet.getString("coursetime");
                String classes = resultSet.getString("numberofclassesperweek");
                String type = resultSet.getString("coursetype");

                courseList.add(new Course(
                        courseId,
                        capacity == null ? "" : capacity,
                        regionName == null ? "" : regionName,
                        mosqueName == null ? "" : mosqueName,
                        regiment == null ? "" : regiment,
                        weeks == null ? "" : weeks,
                        time == null ? "" : time,
                        classes == null ? "" : classes,
                        type == null ? "" : type
                ));
            }

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        courseView.setItems(courseList);

        courseAddDelete.setCellFactory(col -> new TableCell<Course, Void>() {
            private final ImageView addIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/plus.png")));
            private final ImageView deleteIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/remove.png")));
            private final HBox pane = new HBox(5);

            {
                addIcon.setFitWidth(10);
                addIcon.setFitHeight(10);
                deleteIcon.setFitWidth(10);
                deleteIcon.setFitHeight(10);
                pane.setAlignment(Pos.CENTER);

                addIcon.setOnMouseClicked(event -> {
                    setAllFalse();
                    addRecitation.setVisible(true);
                    selectedCourseForRecitation = getTableView().getItems().get(getIndex());
                });


                deleteIcon.setOnMouseClicked(event -> {
                    Course course = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null,
                            "Delete course " + course.getCourseId() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(course);
                        try {
                            Connection conn = DriverManager.getConnection(
                                    "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM course WHERE courseid = ?");
                            stmt.setInt(1, Integer.parseInt(course.getCourseId()));
                            stmt.executeUpdate();
                            conn.close();
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
                        }
                    }
                });

                pane.getChildren().addAll(deleteIcon,addIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    @FXML
    public void onSaveRecitation(MouseEvent mouseEvent) {
        Course selectedCourse = courseView.getSelectionModel().getSelectedItem();
        if (selectedCourse == null) {
            JOptionPane.showMessageDialog(null, "Please select a course first.");
            return;
        }

        String recitationId = recitationIdField.getText().trim();
        String recitationType = recitationTypeField.getText().trim();
        String verseBegin = verseBeginField.getText().trim();
        String verseEnd = verseEndField.getText().trim();
        String partName = partNameField.getText().trim();
        String surahName = surahNameField.getText().trim();
        String coursID = selectedCourse.getCourseId();




        if (recitationId.isEmpty() || recitationType.isEmpty() || verseBegin.isEmpty()
                || verseEnd.isEmpty() || partName.isEmpty() || surahName.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.");
            return;
        }

        try (Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {

            PreparedStatement getTeacherStmt = connection.prepareStatement("""
            SELECT teacherid FROM teacher WHERE courseid = ?
        """);
            getTeacherStmt.setInt(1, Integer.parseInt(coursID));
            ResultSet teacherResult = getTeacherStmt.executeQuery();
            if (!teacherResult.next()) {
                JOptionPane.showMessageDialog(null, "No teacher found for this regiment.");
                return;
            }
            int teacherId = teacherResult.getInt("teacherid");
            PreparedStatement insertRecStmt = connection.prepareStatement("""
            INSERT INTO recitation (recitationid, type, versebegin, verseend, surahname, partname)
            VALUES (?, ?, ?, ?, ?, ?)
        """);
            insertRecStmt.setInt(1, Integer.parseInt(recitationId));
            insertRecStmt.setString(2, recitationType);
            insertRecStmt.setString(3, verseBegin);
            insertRecStmt.setString(4, verseEnd);
            insertRecStmt.setString(5, surahName);
            insertRecStmt.setString(6, partName);
            insertRecStmt.executeUpdate();
            PreparedStatement maxLessonStmt = connection.prepareStatement("""
            SELECT COALESCE(MAX(lessonnumber), 0) + 1 AS next_lesson
            FROM rec_teacher
            WHERE teacherid = ?
        """);
            maxLessonStmt.setInt(1, teacherId);
            ResultSet lessonResult = maxLessonStmt.executeQuery();
            int lessonNumber = 1;
            if (lessonResult.next()) {
                lessonNumber = lessonResult.getInt("next_lesson");
            }
            PreparedStatement insertRecTeacherStmt = connection.prepareStatement("""
            INSERT INTO rec_teacher (recitationid, teacherid, lessonnumber)
            VALUES (?, ?, ?)
        """);
            insertRecTeacherStmt.setInt(1, Integer.parseInt(recitationId));
            insertRecTeacherStmt.setInt(2, teacherId);
            insertRecTeacherStmt.setInt(3, lessonNumber);
            insertRecTeacherStmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Recitation and teacher assignment saved successfully.");
            loadStudentDataFromDatabase();
        } catch (SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            e.printStackTrace();
        }

    }


    public void loadStudentDataFromDatabase() {
        presenceColumn.setCellValueFactory(cellData -> cellData.getValue().presenceProperty());
        recitationColumn.setCellValueFactory(cellData -> cellData.getValue().recitationProperty());
        courseIdColumn.setCellValueFactory(cellData -> cellData.getValue().courseIdProperty());
        regimentIdColumn.setCellValueFactory(cellData -> cellData.getValue().regimentIdProperty());
        studentIdColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        studentNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        studentEmailColumn.setCellValueFactory(cellData -> cellData.getValue().emailProperty());
        studentAddressColumn.setCellValueFactory(cellData -> cellData.getValue().addressProperty());
        gradeColumn.setCellValueFactory(cellData -> cellData.getValue().gradeProperty());

        studentList.clear();

        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";

            Connection connection = DriverManager.getConnection(url, user, password);

            String query = """
              SELECT
                u.userid,
                u.username,
                u.email,
                u.placeofresidence,
                s.courseid,
                s.regimentid,
                g.garde AS grades,
                g.presencestatus AS presence,
                r.surahname,
                r.versebegin,
                r.verseend,
                r.recitationid
                FROM users u
                       LEFT JOIN student s ON u.userid = s.studentid
                       LEFT JOIN teacher t ON s.courseid = t.courseid
                       LEFT JOIN rec_teacher rt ON t.teacherid = rt.teacherid
                       LEFT JOIN recitation r ON rt.recitationid = r.recitationid
                       LEFT JOIN grades g ON s.studentid = g.studentid AND r.recitationid = g.recitationid
                       WHERE u.role = 'student' AND t.teacherid = ?
                       """;

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(x)); // x should be a valid teacher ID as String
            ResultSet resultSet = statement.executeQuery();

            Map<String, Student> studentMap = new HashMap<>();

            while (resultSet.next()) {
                String surah = resultSet.getString("surahname");
                String verseBegin = resultSet.getString("versebegin");
                String verseEnd = resultSet.getString("verseend");



                String recitation = "";
                if (surah != null && verseBegin != null && verseEnd != null) {
                    recitation = surah + " " + verseBegin + "-" + verseEnd;
                }


                String id = String.valueOf(resultSet.getInt("userid"));
                String name = resultSet.getString("username");
                String email = resultSet.getString("email");
                String address = resultSet.getString("placeofresidence");
                String courseId = resultSet.getString("courseid");
                String regimentId = resultSet.getString("regimentid");
                String grade = resultSet.getString("grades");
                String presence = resultSet.getString("presence");
                int recitationId = resultSet.getInt("recitationid");

                if (studentMap.containsKey(id)) {
                    Student existingStudent = studentMap.get(id);
                    String existingRecitation = existingStudent.getRecitation();

                    existingStudent.setRecitation(recitation);
                } else {
                    Student student = new Student(
                            id,
                            name,
                            address,
                            email,
                            recitation,
                            grade,
                            presence,
                            courseId == null ? "" : courseId,
                            regimentId == null ? "" : regimentId
                    );
                    studentMap.put(id, student);
                }
            }

            studentList.clear();
            studentList.addAll(studentMap.values());
            System.out.println("Loading students for teacher ID: " + x);
            stuViews.setItems(studentList);

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Setup add and delete icons column
        addDelete.setCellValueFactory(param -> null); // placeholder

        addDelete.setCellFactory(col -> new TableCell<Student, Void>() {
            private final ImageView addIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/plus.png")));
            private final ImageView deleteIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/remove.png")));
            private final HBox pane = new HBox(10); // spacing between icons

            {
                addIcon.setFitWidth(20);
                addIcon.setFitHeight(20);
                deleteIcon.setFitWidth(20);
                deleteIcon.setFitHeight(20);
                pane.setAlignment(Pos.CENTER);

                addIcon.setOnMouseClicked(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    showAddStudentCourseDialog(student);
                });

                deleteIcon.setOnMouseClicked(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null, "Delete " + student.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(student);
                        try {
                            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE userid = ?");
                            stmt.setInt(1, Integer.parseInt(student.getId()));
                            stmt.executeUpdate();
                            conn.close();
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
                        }
                    }
                });

                pane.getChildren().addAll(addIcon, deleteIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });

        // Make TableView editable
        stuViews.setEditable(true);

        // Grade column editable and commit handler
        gradeColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        gradeColumn.setOnEditCommit(event -> {
            Student student = event.getRowValue();
            String newGrade = event.getNewValue();
            student.setGrade(newGrade);

            String grade = student.getGrade();
            String presence = student.getPresence();

            if (grade != null && !grade.isEmpty() && presence != null && !presence.isEmpty()) {
                insertGradeRecord(student);
            }
        });

        // Presence column editable and commit handler
        presenceColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        presenceColumn.setOnEditCommit(event -> {
            Student student = event.getRowValue();
            String newPresence = event.getNewValue();
            student.setPresence(newPresence);

            String grade = student.getGrade();
            String presence = student.getPresence();

            if (grade != null && !grade.isEmpty() && presence != null && !presence.isEmpty()) {
                insertGradeRecord(student);
            }

        });

    }


    private void insertGradeRecord(Student student) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {

            String recitation = student.getRecitation();
            if (recitation == null || recitation.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Recitation info missing for student " + student.getId());
                return;
            }

            int spaceIndex = recitation.indexOf(' ');
            if (spaceIndex == -1) {
                JOptionPane.showMessageDialog(null, "Recitation format invalid for student " + student.getId());
                return;
            }
            String surahName = recitation.substring(0, spaceIndex).trim();
            String versesPart = recitation.substring(spaceIndex + 1).trim();
            String[] verses = versesPart.split("-");
            if (verses.length != 2) {
                JOptionPane.showMessageDialog(null, "Recitation verses format invalid for student " + student.getId());
                return;
            }
            String verseBegin = verses[0].trim();
            String verseEnd = verses[1].trim();

            String recIdQuery = """
    SELECT r.recitationid
    FROM recitation r
    JOIN rec_teacher rt ON r.recitationid = rt.recitationid
    WHERE rt.teacherid = ?
      AND TRIM(r.surahname) ILIKE ?
      AND TRIM(r.versebegin) = ?
      AND TRIM(r.verseend) = ?
""";
            PreparedStatement recIdStmt = conn.prepareStatement(recIdQuery);
            recIdStmt.setInt(1, Integer.parseInt(tech));
            recIdStmt.setString(2, surahName);
            recIdStmt.setString(3, verseBegin);
            recIdStmt.setString(4, verseEnd);
            ResultSet rs = recIdStmt.executeQuery();

            Integer recitationId ;
            if (rs.next()) {
                recitationId = rs.getInt("recitationid");
            } else {
                JOptionPane.showMessageDialog(null, "No matching recitation found for " + recitation);
                return;
            }

            PreparedStatement insertStmt = conn.prepareStatement("""
    INSERT INTO grades (studentid, recitationid, date, garde, presencestatus)
    VALUES (?, ?, CURRENT_DATE, ?, ?)
    ON CONFLICT (studentid, recitationid)
    DO UPDATE SET garde = EXCLUDED.garde, presencestatus = EXCLUDED.presencestatus
""");
            insertStmt.setInt(1, Integer.parseInt(student.getId()));
            insertStmt.setInt(2, recitationId);  // <--- use this directly
            insertStmt.setString(3, student.getGrade());
            insertStmt.setString(4, student.getPresence());
            insertStmt.executeUpdate();

            System.out.println("Grade record inserted for student " + student.getId());




        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error inserting grade: " + e.getMessage());
        }
    }



    private void showAddStudentCourseDialog(Student student) {
        Dialog<Pair<String, String>> dialog = new Dialog<>();
        dialog.setTitle("Add Student to Course");
        dialog.setHeaderText("Enter Course ID for " + student.getName());
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        TextField courseIdField = new TextField();
        courseIdField.setPromptText("Course ID");
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        grid.add(new Label("Course ID:"), 0, 0);
        grid.add(courseIdField, 1, 0);
        dialog.getDialogPane().setContent(grid);
        Platform.runLater(courseIdField::requestFocus);
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new Pair<>(courseIdField.getText(), student.getId());
            }
            return null;
        });
        Optional<Pair<String, String>> result = dialog.showAndWait();
        result.ifPresent(pair -> {
            String courseId = pair.getKey();
            String studentId = pair.getValue();
            if (courseId != null && !courseId.isEmpty()) {
                try {
                    // Get the regiment ID for the course
                    Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                    // First, check if the course exists
                    PreparedStatement checkStmt = conn.prepareStatement("SELECT regimentid FROM course WHERE courseid = ?");
                    checkStmt.setInt(1, Integer.parseInt(courseId));
                    ResultSet rs = checkStmt.executeQuery();
                    if (rs.next()) {
                        String regimentId = rs.getString("regimentid");
                        // Insert the student into the student_course table (or whatever your table is called)
                        PreparedStatement insertStmt = conn.prepareStatement(
                                "INSERT INTO student (studentid,courseid, regimentid) " +
                                        "VALUES (?, ?, ?)");
                        insertStmt.setInt(1, Integer.parseInt(studentId));
                        insertStmt.setInt(2, Integer.parseInt(courseId));
                        insertStmt.setInt(3, Integer.parseInt(regimentId));
                        insertStmt.executeUpdate();
                        // Update the table view
                        student.setCourseId(courseId);
                        student.setRegimentId(regimentId);
                        student.setRecitation("");
                        student.setGrade("");
                        student.setPresence("");
                        stuViews.refresh();
                        JOptionPane.showMessageDialog(null, "Student added to course successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Course ID not found!");
                    }

                    conn.close();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                }
            }
        });
    }
        private List<Course> getAllCoursesFromDatabase() {
            List<Course> courses = new ArrayList<>();

            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";

            String query = "SELECT courseid, coursecapacity, regionname, mosquename, regimentid, " +
                    "numberofweeks, coursetime, numberofclassesperweek, coursetype FROM course";

            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement ps = con.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String courseId = String.valueOf(rs.getInt("courseid"));
                    String courseCapacity = String.valueOf(rs.getInt("coursecapacity"));
                    String regionName = rs.getString("regionname");
                    String mosqueName = rs.getString("mosquename");
                    String regimentId = String.valueOf(rs.getInt("regimentid"));
                    String numberOfWeeks = String.valueOf(rs.getInt("numberofweeks"));
                    String courseTime = rs.getTime("coursetime").toString();
                    String numberOfClassesPerWeek = String.valueOf(rs.getInt("numberofclassesperweek"));
                    String courseType = rs.getString("coursetype");

                    Course course = new Course(courseId, courseCapacity, regionName, mosqueName,
                            regimentId, numberOfWeeks, courseTime, numberOfClassesPerWeek, courseType);

                    courses.add(course);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            return courses;
        }



    private void refreshHome () {
            setAllFalse();
            homeTeacher.setVisible(true);

            // Clear previous bar chart data to avoid duplicates
            barChart.getData().clear();
            loadCourseCapacitiesIntoBarChart(barChart);

            stuViews.setRowFactory(tv -> new TableRow<>() {
                @Override
                protected void updateItem(Student item, boolean empty) {
                    super.updateItem(item, empty);
                    if (!empty) {
                        setStyle("-fx-background-color: white;");
                    }
                }
            });

            // Load data from DB or other sources (implement these methods)
           // loadCourseDataFromDatabase();
        //loadStudentDataFromDatabase();
        loadRegimentDataFromDatabase();

            // Count once and reuse values
            int RegimentCount = countRegiment();
            int courseCount = countCourses();
           int studentCount = countStudents();

            Platform.runLater(() -> {
                animateCountUp(dynamicCourse, courseCount);
                animateCountUp(dynamicRegiment, RegimentCount);
               animateCountUp(dynamicStudent, studentCount);
            });
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("Regiment", RegimentCount),
                    new PieChart.Data("Courses", courseCount),
                    new PieChart.Data("Students", studentCount),
                    new PieChart.Data("Admin", 2) // Added Admin with fixed count 2
            );

            pieChart.setData(pieChartData);
            pieChart.getData().forEach(data -> {
                String name = data.getName();
                Node node = data.getNode();

                switch (name) {
                    case "Regiment" -> node.setStyle("-fx-pie-color: #ffffe5;");  // Greenish
                    case "Courses" -> node.setStyle("-fx-pie-color: #805a4a;");   // Blue
                    case "Students" -> node.setStyle("-fx-pie-color: #2e9963;");  // Dark teal
                    case "Admin" -> node.setStyle("-fx-pie-color: #1e6262;");     // Red
                }
            });

            Platform.runLater(() -> {
                double radius = 60;
                int size = pieChartData.size();

                for (int i = 0; i < size; i++) {
                    PieChart.Data data = pieChartData.get(i);
                    Node slice = data.getNode();
                    double angle = Math.toRadians((360.0 / size) * i);
                    slice.setTranslateX(radius * Math.cos(angle));
                    slice.setTranslateY(radius * Math.sin(angle));
                }

                Timeline timeline = new Timeline();
                for (PieChart.Data data : pieChartData) {
                    Node slice = data.getNode();
                    timeline.getKeyFrames().addAll(
                            new KeyFrame(Duration.seconds(3),
                                    new KeyValue(slice.translateXProperty(), 0, Interpolator.EASE_BOTH),
                                    new KeyValue(slice.translateYProperty(), 0, Interpolator.EASE_BOTH)
                            )
                    );
                }
                timeline.play();

                // Change pie chart label colors
                Set<Node> labels = pieChart.lookupAll(".chart-pie-label");
                for (Node label : labels) {
                    if (label instanceof Text text) {
                        text.setFill(Color.ANTIQUEWHITE);
                    }
                }
            });
        }
    public void loadRegimentDataFromDatabase() {
        regimentList.clear();
        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            Connection connection = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");

            String query = "SELECT regimentid, numberoflessons FROM regiment";

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String regimentId = resultSet.getString("regimentid");
                String lessons = resultSet.getString("numberoflessons");

                regimentList.add(new Regiment(
                        regimentId,
                        lessons
                ));
            }

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public void onSearchStudent(MouseEvent mouseEvent) {
        String keyword = searchStudent.getText().toLowerCase().trim();

        if (keyword.isEmpty()) {
            stuViews.setItems(studentList); // Reset full list
            return;
        }

        ObservableList<Student> filteredList = studentList.filtered(student ->
                student.getId().toLowerCase().contains(keyword) ||
                        student.getName().toLowerCase().contains(keyword) ||
                        student.getEmail().toLowerCase().contains(keyword) ||
                        student.getAddress().toLowerCase().contains(keyword) ||
                        student.getRecitation().toLowerCase().contains(keyword) ||
                        student.getGrade().toLowerCase().contains(keyword) ||
                        student.getPresence().toLowerCase().contains(keyword) ||
                        student.getCourseId().toLowerCase().contains(keyword) ||
                        student.getRegimentId().toLowerCase().contains(keyword)
        );

        stuViews.setItems(filteredList);
        searchStudent.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                stuViews.setItems(studentList);
                setupAddDeleteIcons();
            }
        });

    }

    private void setupAddDeleteIcons() {
        addDelete.setCellValueFactory(param -> null); // since we're just showing icons, no data binding

        addDelete.setCellFactory(col -> new TableCell<Student, Void>() {
            private final ImageView addIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/plus.png")));
            private final ImageView deleteIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/remove.png")));
            private final HBox pane = new HBox(10);

            {
                addIcon.setFitWidth(20);
                addIcon.setFitHeight(20);
                deleteIcon.setFitWidth(20);
                deleteIcon.setFitHeight(20);
                pane.setAlignment(Pos.CENTER);

                addIcon.setOnMouseClicked(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    showAddStudentCourseDialog(student);
                });

                deleteIcon.setOnMouseClicked(event -> {
                    Student student = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null, "Delete " + student.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(student);
                        try {
                            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE userid = ?");
                            stmt.setInt(1, Integer.parseInt(student.getId()));
                            stmt.executeUpdate();
                            conn.close();
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
                        }
                    }
                });

                pane.getChildren().addAll(addIcon, deleteIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    public void onSearchCourse(MouseEvent mouseEvent) {
        String keyword = searchCourse.getText().toLowerCase().trim();  // assume you have a TextField named courseSearchTextField

        if (keyword.isEmpty()) {
            courseView.setItems(courseList);
            return;
        }

        ObservableList<Course> filteredList = courseList.filtered(course ->
                course.getCourseId().toLowerCase().contains(keyword) ||
                        course.getCourseCapacity().toLowerCase().contains(keyword) ||
                        course.getRegionName().toLowerCase().contains(keyword) ||
                        course.getMosqueName().toLowerCase().contains(keyword) ||
                        course.getRegimentId().toLowerCase().contains(keyword) ||
                        course.getNumberOfWeeks().toLowerCase().contains(keyword) ||
                        course.getCourseTime().toLowerCase().contains(keyword) ||
                        course.getNumberOfClassesPerWeek().toLowerCase().contains(keyword) ||
                        course.getCourseType().toLowerCase().contains(keyword)
        );

        courseView.setItems(filteredList);
        searchCourse.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.trim().isEmpty()) {
                courseView.setItems(courseList);    // reset items
                resetDeleteColumnCellFactory();
            }
        });


    }

    private void resetDeleteColumnCellFactory() {
        courseAddDelete.setCellFactory(col -> new TableCell<Course, Void>() {
            private final ImageView deleteIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/remove.png")));
            private final HBox pane = new HBox(10);
            {
                deleteIcon.setFitWidth(20);
                deleteIcon.setFitHeight(20);
                pane.setAlignment(Pos.CENTER);

                deleteIcon.setOnMouseClicked(event -> {
                    Course course = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null,
                            "Delete course " + course.getCourseId() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(course);
                        try {
                            Connection conn = DriverManager.getConnection(
                                    "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM course WHERE courseid = ?");
                            stmt.setInt(1, Integer.parseInt(course.getCourseId()));
                            stmt.executeUpdate();
                            conn.close();
                        } catch (Exception e) {
                            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
                        }
                    }
                });

                pane.getChildren().add(deleteIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    public void onSaveChange(MouseEvent mouseEvent) {
        String currPassword = currentPass.getText();
        String newPassword = newPass.getText();

        if (newPassword.isBlank() || currPassword.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields.");
            return;
        }

        String dbUser = "postgres";
        String dbPassword = "123456";
        String url = "jdbc:postgresql://localhost:5432/postgres";

        try {
            Connection con = DriverManager.getConnection(url, dbUser, dbPassword);

            // Step 1: Get current password from DB
            String checkSql = "SELECT userpassword FROM users WHERE username = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1,teacherName.getText()
            );
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                String dbPasswordValue = rs.getString("userpassword");

                if (!dbPasswordValue.equals(currPassword)) {
                    JOptionPane.showMessageDialog(null, "Current password is incorrect.");
                    con.close();
                    return;
                }

                // Step 2: Update password
                String updateSql = "UPDATE users SET userpassword = ? WHERE username = ?";
                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setString(1, newPassword);
                updatePs.setString(2, teacherName.getText());

                int rowsUpdated = updatePs.executeUpdate();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(null, "Password changed successfully.");
                    currentPass.setText("");
                    newPass.setText("");

                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update password.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "User not found.");
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }

    }


    public void onRecitationsClick(MouseEvent mouseEvent) {
        setAllFalse();
        viewRec.setVisible(true);
        // Column that shows: surahname versebegin-verseend
        recitationRec.setCellValueFactory(cellData -> {
            Recitation rec = cellData.getValue();
            String display = rec.getSurahName() + " " + rec.getVerseBegin() + "-" + rec.getVerseEnd();
            return new SimpleStringProperty(display);
        });

        // Column that shows: recitation ID
        idRec.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getRecitationId())
        );

        typeRec.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getType())
        );

        partRec.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPartName())
        );

        recitationList.clear();

        try {
            Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");

            String query = """
    SELECT r.*
    FROM recitation r
    JOIN rec_teacher rt ON r.recitationid = rt.recitationid
    WHERE rt.teacherid = ?
""";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(x));
            ResultSet resultSet = statement.executeQuery();


            while (resultSet.next()) {
                Recitation recitation = new Recitation(
                        resultSet.getString("recitationid"),
                        resultSet.getString("type"),
                        resultSet.getString("versebegin"),
                        resultSet.getString("verseend"),
                        resultSet.getString("surahname"),
                        resultSet.getString("partname")
                );
                recitationList.add(recitation);
            }

            recViews.setItems(recitationList);

            connection.close();


        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading recitations: " + e.getMessage());
        }
        delRec.setCellFactory(col -> new TableCell<Recitation, Void>() {
            private final ImageView addIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/plus.png")));
            private final HBox pane = new HBox(10); // spacing between icons

            {
                addIcon.setFitWidth(20);
                addIcon.setFitHeight(20);
                addIcon.setOnMouseClicked(event -> {
                    Recitation selectedRec = getTableView().getItems().get(getIndex());

                    int recitationIdInt;
                    try {
                        recitationIdInt = Integer.parseInt(selectedRec.getRecitationId());
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid recitation ID format: " + selectedRec.getRecitationId());
                        return;
                    }

                    try {
                        Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");

                        String sql = """
            SELECT u.username, g.garde, g.presencestatus
            FROM recitation r
            JOIN rec_teacher rt ON r.recitationid = rt.recitationid
            JOIN teacher t ON rt.teacherid = t.teacherid
            JOIN course c ON t.courseid = c.courseid
            JOIN student s ON c.courseid = s.courseid
            JOIN "users" u ON s.studentid = u.userid
            LEFT JOIN grades g ON g.studentid = s.studentid AND g.recitationid = r.recitationid
            WHERE r.recitationid = ?
        """;

                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, recitationIdInt);

                        ResultSet rs = stmt.executeQuery();

                        cardContainer.getChildren().clear();
                        cardContainer.setSpacing(23); // Gap between cards


                        while (rs.next()) {
                            String studentName = rs.getString("username");
                            String grade = rs.getString("garde");
                            String presence = rs.getString("presencestatus");

                            VBox card = new VBox(5);
                            card.setPadding(new Insets(10));
                            card.setStyle("-fx-border-radius: 8; -fx-background-color: #1f1d1d; -fx-background-radius: 8;");
                            DropShadow shadow = new DropShadow();
                            shadow.setRadius(30);       // how soft the shadow is
                            shadow.setOffsetX(0);       // no horizontal shift
                            shadow.setOffsetY(0);       // no vertical shift
                            shadow.setColor(Color.rgb(0, 0, 0, 1)); // black with 50% opacity

                            card.setEffect(shadow);
                            Label nameLabel = new Label(studentName);
                            nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                            nameLabel.setTextFill(Color.web("#ffffe5"));
                            VBox nameBox = new VBox(nameLabel);
                            nameBox.setAlignment(Pos.CENTER);
                            nameLabel.setPadding(new Insets(20, 0, 20, 20));
                            VBox gradeBox = new VBox(2);
                            gradeBox.setAlignment(Pos.CENTER);
                            Label gradeTitle = new Label("Grade");
                            gradeTitle.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
                            gradeTitle.setTextFill(Color.web("#ffffe5"));
                            gradeBox.setPadding(new Insets(20, 0, 20, 0));
                            Label gradeLabel = new Label(grade);
                            gradeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                            gradeLabel.setTextFill(Color.web("#ffffe5"));

                            gradeBox.getChildren().addAll(gradeTitle, gradeLabel);


                            VBox presenceBox = new VBox(2);
                            presenceBox.setPadding(new Insets(20, 0, 20, 0));
                            presenceBox.setAlignment(Pos.CENTER);
                            Label presenceTitle = new Label("Presence");
                            presenceTitle.setFont(Font.font("Arial", FontWeight.NORMAL, 13));
                            presenceTitle.setTextFill(Color.web("#ffffe5"));

                            if ("yes".equalsIgnoreCase(presence)) {
                                ImageView presenceIcon = new ImageView(new Image(getClass().getResourceAsStream("/photos/check.png")));
                                presenceIcon.setFitWidth(20);
                                presenceIcon.setFitHeight(20);
                                presenceBox.getChildren().addAll(presenceTitle, presenceIcon);
                            } else {
                                Label presenceLabel = new Label(presence);
                                presenceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
                                presenceLabel.setTextFill(Color.web("#ffffe5"));
                                presenceBox.getChildren().addAll(presenceTitle, presenceLabel);
                            }
                            HBox infoBox = new HBox(30); // spacing between elements
                            infoBox.getChildren().addAll(nameLabel, gradeBox, presenceBox);
                            infoBox.setAlignment(Pos.CENTER_LEFT);

                            card.setPrefWidth(400);
                            card.setPrefHeight(100);
                            HBox.setHgrow(nameBox, Priority.ALWAYS);
                            HBox.setHgrow(gradeBox, Priority.ALWAYS);
                            HBox.setHgrow(presenceBox, Priority.ALWAYS);

                            nameBox.setMaxWidth(Double.MAX_VALUE);
                            gradeBox.setMaxWidth(Double.MAX_VALUE);
                            presenceBox.setMaxWidth(Double.MAX_VALUE);
                            card.getChildren().add(infoBox);

                            cardContainer.getChildren().add(card);
                        }

                        rs.close();
                        stmt.close();
                        conn.close();

                        setAllFalse();
                        scrollPane.setVisible(true);

                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Error loading students: " + ex.getMessage());
                    }
                });

                pane.getChildren().addAll(addIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });


    }

    public void onSearchRecitation(MouseEvent mouseEvent) {
        String keyword = searchRecitation.getText().toLowerCase().trim(); // your TextField for search input

        if (keyword.isEmpty()) {
            recViews.setItems(recitationList);
            //resetRecitationDeleteColumnCellFactory(); // if you have delete icons for recitations
            return;
        }

        ObservableList<Recitation> filteredList = recitationList.filtered(rec ->
                (rec.getSurahName() != null && rec.getSurahName().toLowerCase().contains(keyword)) ||
                        (rec.getRecitationId() != null && rec.getRecitationId().toLowerCase().contains(keyword)) ||
                        (rec.getType() != null && rec.getType().toLowerCase().contains(keyword)) ||
                        (rec.getPartName() != null && rec.getPartName().toLowerCase().contains(keyword)) ||
                        (rec.getVerseBegin() != null && rec.getVerseBegin().toLowerCase().contains(keyword)) ||
                        (rec.getVerseEnd() != null && rec.getVerseEnd().toLowerCase().contains(keyword))
        );

        recViews.setItems(filteredList);

        // Optional: clear filter if search box emptied
        searchRecitation.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                recViews.setItems(recitationList);
               // resetRecitationDeleteColumnCellFactory();
            }
        });
    }
    @FXML
    void onLogOutTeacher(MouseEvent event) {
        try {
            // Close the current stage

            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            // Load the log.fxml
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("log.fxml"));
            Parent root = fxmlLoader.load();

            // Show it in a new stage
            Stage newStage = new Stage();
            newStage.setTitle("Login");
            newStage.setScene(new Scene(root));
            newStage.show();

        } catch (IOException e) {
            e.printStackTrace(); // Print error for debugging
        }
    }
    @FXML
    void onCancelTeacher(MouseEvent event) {
        setAllFalse();
        homeTeacher.setVisible(true);
    }

    @FXML
    void onShowClicked() {
        try {
            InputStream ins = getClass().getResourceAsStream("/reports/CertificateNew.jrxml");
            if (ins == null) {
                throw new FileNotFoundException("JRXML file not found in resources!");
            }

            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";
            Connection con = DriverManager.getConnection(url, user, password);

            Map<String, Object> parameters = new HashMap<>();
            parameters.put("studentid", Integer.parseInt(studentIDToConfirm.getText())); // pass only the ID

            JasperDesign jd = JRXmlLoader.load(ins);
            JasperReport jr = JasperCompileManager.compileReport(jd);
            JasperPrint jp = JasperFillManager.fillReport(jr, parameters, con);

            JFrame frame = new JFrame("Certificate Report");
            frame.getContentPane().add(new JRViewer(jp));

            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            int width = (int) (screenSize.width * 0.9);
            int height = (int) (screenSize.height * 0.9);

            frame.setSize(width, height);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, "Error: " + ee.getMessage());
            ee.printStackTrace();
        }
    }





    public void dato(TextField userIDField) {
        x=userIDField.getText();
        loadStudentDataFromDatabase();
        loadCourseDataFromDatabase();
        int studentCount = countStudents();
        int RegimentCount = countRegiment();
        int courseCount = countCourses();
        Platform.runLater(() -> {
            animateCountUp(dynamicStudent, studentCount);
            animateCountUp(dynamicRegiment, RegimentCount);
            animateCountUp(dynamicCourse, courseCount);
        });
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                new PieChart.Data("Regiment", RegimentCount),
                new PieChart.Data("Courses", courseCount),
                new PieChart.Data("Students", studentCount),
                new PieChart.Data("Admin", 2) // Added Admin with fixed count 2
        );

        pieChart.setData(pieChartData);
        pieChart.getData().forEach(data -> {
            String name = data.getName();
            Node node = data.getNode();

            switch (name) {
                case "Regiment" -> node.setStyle("-fx-pie-color: #ffffe5;");  // Greenish
                case "Courses" -> node.setStyle("-fx-pie-color: #805a4a;");   // Blue
                case "Students" -> node.setStyle("-fx-pie-color: #2e9963;");  // Dark teal
                case "Admin" -> node.setStyle("-fx-pie-color: #1e6262;");     // Red
            }
        });

        Platform.runLater(() -> {
            double radius = 60;
            int size = pieChartData.size();

            for (int i = 0; i < size; i++) {
                PieChart.Data data = pieChartData.get(i);
                Node slice = data.getNode();
                double angle = Math.toRadians((360.0 / size) * i);
                slice.setTranslateX(radius * Math.cos(angle));
                slice.setTranslateY(radius * Math.sin(angle));
            }

            Timeline timeline = new Timeline();
            for (PieChart.Data data : pieChartData) {
                Node slice = data.getNode();
                timeline.getKeyFrames().addAll(
                        new KeyFrame(Duration.seconds(3),
                                new KeyValue(slice.translateXProperty(), 0, Interpolator.EASE_BOTH),
                                new KeyValue(slice.translateYProperty(), 0, Interpolator.EASE_BOTH)
                        )
                );
            }
            timeline.play();

            // Change pie chart label colors
            Set<Node> labels = pieChart.lookupAll(".chart-pie-label");
            for (Node label : labels) {
                if (label instanceof Text text) {
                    text.setFill(Color.ANTIQUEWHITE);
                }
            }
        });
    }


    public void qual(String text) {
        this.y=text;
    }

    private File selectedPhoto;
    @FXML
    private ImageView imageView;
    @FXML
    void onPictureClicked(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();
        selectedPhoto = fileChooser.showOpenDialog(((Node) event.getSource()).getScene().getWindow());
        if (selectedPhoto != null) {
            System.out.println("Selected photo: " + selectedPhoto.getAbsolutePath());
            if (imageView != null) {
                imageView.setImage(new javafx.scene.image.Image(selectedPhoto.toURI().toString()));
            }
        }
    }
    @FXML
    public void onUpdateClicked(MouseEvent mouseEvent) {
        String query = """
        UPDATE users
        SET username = ?, email = ?, phonenumber = ?, dateofbirth = ?, registerationdate = ?, placeofresidence = ?, photo = ?
        WHERE userid = ?
    """;

        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Collect data from fields
            String username = updateName.getText();
            String email = updateEmail.getText();
            String phone = updatePhoneNumber.getText();
            LocalDate dob = updateDateOfBirth.getValue();
            LocalDate regDate = updateRegisterationDate.getValue();
            String placeOfResidence = String.format("%s, %s, %s",
                    updateCountry.getText(),
                    updateCity.getText(),
                    updateStreet.getText()
            );

            stmt.setString(1, username);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setDate(4, Date.valueOf(dob));
            stmt.setDate(5, Date.valueOf(regDate));
            stmt.setString(6, placeOfResidence);

            FileInputStream fis = null;

            if (selectedPhoto != null) {
                fis = new FileInputStream(selectedPhoto);
                stmt.setBinaryStream(7, fis, (int) selectedPhoto.length());
            } else {
                stmt.setNull(7, java.sql.Types.BINARY);
            }

            stmt.setInt(8, teacherUserId);

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("User updated successfully!");
                if (selectedPhoto != null) {
                    selectedImage1.setImage(new Image(selectedPhoto.toURI().toString()));
                }
            } else {
                System.out.println("No user updated (check user ID).");
            }

            // Only close the stream after update is finished
            if (fis != null) {
                fis.close();
            }

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }

    private int teacherUserId;
    public void setTeacherUserId(int id) {
        this.teacherUserId = id;
    }
    public void onProfileClick(MouseEvent mouseEvent) {
        setAllFalse();
        updatePane.setVisible(true);

        String query = """
        SELECT username, email, phonenumber, dateofbirth, registerationdate, photo, placeofresidence
        FROM users
        WHERE userid = ?
    """;

        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, teacherUserId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                updateName.setText(rs.getString("username"));
                updateEmail.setText(rs.getString("email"));
                updatePhoneNumber.setText(rs.getString("phonenumber"));
                updateDateOfBirth.setValue(rs.getDate("dateofbirth").toLocalDate());
                updateRegisterationDate.setValue(rs.getDate("registerationdate").toLocalDate());

                String address = rs.getString("placeofresidence");
                if (address != null && !address.isEmpty()) {
                    String[] parts = address.contains(",") ? address.split(",\\s*") : address.split("\\s+");
                    updateCountry.setText(parts.length > 0 ? parts[0] : "");
                    updateCity.setText(parts.length > 1 ? parts[1] : "");
                    updateStreet.setText(parts.length > 2 ? parts[2] : "");
                }

                // Load and display the image
                InputStream photoStream = rs.getBinaryStream("photo");
                if (photoStream != null) {
                    Image image = new Image(photoStream);
                    selectedImage1.setImage(image);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void onGradesPrint(MouseEvent mouseEvent) {
        try {
            InputStream ins = getClass().getResourceAsStream("/reports/Grades.jrxml");
            if (ins == null) {
                throw new FileNotFoundException("JRXML file not found in resources!");
            }

            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";
            Connection con = DriverManager.getConnection(url, user, password);

            // 👇 Pass the teacher ID to the report
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("teacherid", Integer.parseInt(tech));  // ensure tech is an integer string

            JasperDesign jd = JRXmlLoader.load(ins);
            JasperReport jr = JasperCompileManager.compileReport(jd);
            JasperPrint jp = JasperFillManager.fillReport(jr, parameters, con);

            JFrame frame = new JFrame("Recitation Report");
            frame.getContentPane().add(new JRViewer(jp));

            // Get screen size and set to 90%
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
            int width = (int) (screenSize.width * 0.9);
            int height = (int) (screenSize.height * 0.9);

            frame.setSize(width, height);
            frame.setLocationRelativeTo(null); // center the frame
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            frame.setVisible(true);

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, ee.getMessage());
            ee.printStackTrace();
        }
    }


}

