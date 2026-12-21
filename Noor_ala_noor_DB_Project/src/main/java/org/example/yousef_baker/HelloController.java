package org.example.yousef_baker;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import javafx.scene.image.ImageView;
import javafx.util.Pair;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.swing.JRViewer;

import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;


public class HelloController implements Initializable {
    @FXML
    private Pane home;
    @FXML
    private Pane addCourse;
    @FXML
    private Pane changePassword;
    @FXML
    private PieChart pieChart;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private Pane viewCourses;

    @FXML
    private Pane viewStudents;

    @FXML
    private Pane viewTeachers;

    @FXML
    private Pane logOut;

    @FXML
    private Text adminName;
    @FXML
    private ImageView selectedImage2;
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
    private TextField numberLessons;

    @FXML
    private TextField regimentId;

    @FXML
    private Pane addReg;

    @FXML
    private TextField lessonField;

    @FXML
    private TextField regimField;

    @FXML
    private TextField courseCapacity;

    @FXML
    private TextField courseCity;

    @FXML
    private TextField courseCountry;

    @FXML
    private TextField courseId;


    @FXML
    private TextField courseStreet;

    @FXML
    private TextField courseTime;

    @FXML
    private TextField courseType;

    @FXML
    private TextField mosqueName;

    @FXML
    private TextField numberOfWeeks;

    @FXML
    private TextField classesPerWeek;

    @FXML
    private TextField currentPass;

    @FXML
    private TextField newPass;

    @FXML
    private TableColumn<Student, Void> addDelete;

    @FXML
    private TableView<Teacher> teachView;

    @FXML
    private TableColumn<Teacher, String> teacheidColumn;

    @FXML
    private TableColumn<Teacher, Void>  teacherAddDelete;

    @FXML
    private TableColumn<Teacher, String>  teacherAddressColumn;

    @FXML
    private TableColumn<Teacher, String>  teacherCourseidColumn;

    @FXML
    private TableColumn<Teacher, String>  teacherEmailColumn;

    @FXML
    private TableColumn<Teacher, String>  teacherQualificationsColumn;

    @FXML
    private TableColumn<Teacher, String>  teacherRegimenidColumn;

    @FXML
    private TableColumn<Teacher, String>  teachernameColumn;

    private String currentAdminName;

    private ObservableList<Teacher> teacherList = FXCollections.observableArrayList();

    private ObservableList<Student> studentList = FXCollections.observableArrayList();

    private String qualific;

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
    private TableView<Course> courseView;

    @FXML
    private TextField searchCourse;

    @FXML
    private TextField searchStudent;

    @FXML
    private TextField searchTeacher;

    ObservableList<Course> courseList = FXCollections.observableArrayList();

    @FXML
    private Text dynamicCourse;

    @FXML
    private Text dynamicStudent;

    @FXML
    private Text dynamicTeacher;



    @FXML
    private DatePicker startDateField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        refreshHome();

    }

    private void refreshHome() {
        setAllFalse();
        home.setVisible(true);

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
        loadCourseDataFromDatabase();
        loadStudentDataFromDatabase();
        loadTeacherData();

        // Count once and reuse values
        int teacherCount = countTeachers();
        int courseCount = countCourses();
        int studentCount = countStudents();

        Platform.runLater(() -> {
            animateCountUp(dynamicCourse, courseCount);
            animateCountUp(dynamicTeacher, teacherCount);
            animateCountUp(dynamicStudent, studentCount);
        });
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                new PieChart.Data("Teachers", teacherCount),
                new PieChart.Data("Courses", courseCount),
                new PieChart.Data("Students", studentCount),
                new PieChart.Data("Admin", 2) // Added Admin with fixed count 2
        );

        pieChart.setData(pieChartData);
        pieChart.getData().forEach(data -> {
            String name = data.getName();
            Node node = data.getNode();

            switch (name) {
                case "Teachers" -> node.setStyle("-fx-pie-color: #ffffe5;");  // Greenish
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

    public int countCourses() {
        if (courseList == null) return 0;
        return courseList.size();
    }

    public int countTeachers() {
        if (teacherList == null) return 0;
        return teacherList.size();
    }

    public int countStudents() {
        if (studentList == null) return 0;
        return studentList.size();
    }




    void setAllFalse() {
        home.setVisible(false);
        viewTeachers.setVisible(false);
        viewCourses.setVisible(false);
        viewStudents.setVisible(false);
        addCourse.setVisible(false);
        changePassword.setVisible(false);
        logOut.setVisible(false);
        addReg.setVisible(false);
    }

    public void dataAdmin(String userName , File photo) {
        this.currentAdminName = userName;
        adminName.setText(userName);
        if (photo != null) {
            selectedImage2.setImage(new javafx.scene.image.Image(photo.toURI().toString()));
        }
    }

public void dataqual(String y){
     qualific = y;
}

    public void dataPhoto(File userPhoto) {
        if (userPhoto != null && userPhoto.exists()) {
            selectedImage2.setImage(new Image(userPhoto.toURI().toString()));
        }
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
            courseid, 
            coursecapacity, 
            regionname, 
            mosquename, 
            regimentid, 
            numberofweeks, 
            coursetime, 
            numberofclassesperweek, 
            coursetype
        FROM course
        """;

            PreparedStatement statement = connection.prepareStatement(query);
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

                pane.getChildren().addAll(deleteIcon);
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }



    public void loadStudentDataFromDatabase() {
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        regimentIdColumn.setCellValueFactory(new PropertyValueFactory<>("regimentId"));

        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        studentEmailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        studentAddressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        courseIdColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        regimentIdColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        courseIdColumn.setOnEditCommit(event -> {
            Student student = event.getRowValue();
            student.setCourseId(event.getNewValue());
            stuViews.refresh();
        });

        regimentIdColumn.setOnEditCommit(event -> {
            Student student = event.getRowValue();
            student.setRegimentId(event.getNewValue());
            stuViews.refresh();
        });

        studentList.clear();

        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";

            Connection connection = DriverManager.getConnection(url, user, password);

            String query = """
            SELECT 
                u.userid, u.username, u.email, u.placeofresidence,
                s.courseid, s.regimentid
            FROM users u
            LEFT JOIN student s ON u.userid = s.studentid
            WHERE u.role = 'student'
            """;

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String id = String.valueOf(resultSet.getInt("userid"));
                String name = resultSet.getString("username");
                String email = resultSet.getString("email");
                String address = resultSet.getString("placeofresidence");
                String courseId = resultSet.getString("courseid");
                String regimentId = resultSet.getString("regimentid");

                studentList.add(new Student(
                        id,
                        name,
                        address,
                        email,
                        "",
                        "",
                        "" ,
                        courseId == null ? "" : courseId,
                        regimentId == null ? "" : regimentId
                ));
            }

            stuViews.setItems(studentList);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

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

    public void loadTeacherData() {
        teacheidColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        teachernameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        teacherEmailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        teacherAddressColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        teacherCourseidColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        teacherRegimenidColumn.setCellValueFactory(new PropertyValueFactory<>("regimentId"));
        teacherQualificationsColumn.setCellValueFactory(new PropertyValueFactory<>("qualification"));

        // Make columns editable
        teacherCourseidColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        teacherRegimenidColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        teacherQualificationsColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        // Update courseId in DB
        teacherCourseidColumn.setOnEditCommit(event -> {
            Teacher teacher = event.getRowValue();
            teacher.setCourseId(event.getNewValue());
            updateTeacherField("courseid", event.getNewValue(), teacher.getId());
            teachView.refresh();
        });

        // Update regimentId in DB
        teacherRegimenidColumn.setOnEditCommit(event -> {
            Teacher teacher = event.getRowValue();
            teacher.setRegimentId(event.getNewValue());
            updateTeacherField("regimentid", event.getNewValue(), teacher.getId());
            teachView.refresh();
        });

        // Update qualification in DB
        teacherQualificationsColumn.setOnEditCommit(event -> {
            Teacher teacher = event.getRowValue();
            teacher.setQualification(event.getNewValue());
            updateTeacherField("qualification", event.getNewValue(), teacher.getId());
            teachView.refresh();
        });

        // Clear and reload data
        teacherList.clear();

        try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            String query = "SELECT u.userid, u.username, u.email, tp.phonenumber, t.courseid, t.regimentid, t.qualification " +
                    "FROM users u " +
                    "LEFT JOIN teacher_phone tp ON u.userid = tp.teacherid " +
                    "LEFT JOIN teacher t ON u.userid = t.teacherid " +
                    "WHERE u.role = 'teacher' AND u.userid > 2";

            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String id = String.valueOf(resultSet.getInt("userid"));
                    String name = resultSet.getString("username");
                    String email = resultSet.getString("email");
                    String phone = resultSet.getString("phonenumber");

                    String courseId = resultSet.getString("courseid");
                    String regimentId = resultSet.getString("regimentid");
                    String qualification = resultSet.getString("qualification");

                    teacherList.add(new Teacher(
                            id,
                            name,
                            email,
                            phone,
                            courseId != null ? courseId : "",
                            regimentId != null ? regimentId : "",
                            qualification != null ? qualification : ""
                    ));
                }
            }

            teachView.setItems(teacherList);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Add/Delete icons
        teacherAddDelete.setCellValueFactory(param -> null);

        teacherAddDelete.setCellFactory(col -> new TableCell<Teacher, Void>() {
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
                    Teacher teacher = getTableView().getItems().get(getIndex());
                    showAssignTeacherCourseDialog(teacher);
                });

                deleteIcon.setOnMouseClicked(event -> {
                    Teacher teacher = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null, "Delete " + teacher.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(teacher);
                        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE userid = ?");
                            stmt.setInt(1, Integer.parseInt(teacher.getId()));
                            stmt.executeUpdate();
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
    private void updateTeacherField(String fieldName, String value, String teacherId) {
        String sql = "UPDATE teacher SET " + fieldName + " = ? WHERE teacherid = ?";
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, value);
            stmt.setInt(2, Integer.parseInt(teacherId));
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void showAssignTeacherCourseDialog(Teacher teacher) {
        Dialog<Pair<String, String>> dialog = new Dialog<>();
        dialog.setTitle("Assign Teacher to Course");
        dialog.setHeaderText("Enter Course ID for " + teacher.getName());

        ButtonType assignButtonType = new ButtonType("Assign", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(assignButtonType, ButtonType.CANCEL);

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
            if (dialogButton == assignButtonType) {
                return new Pair<>(courseIdField.getText(), teacher.getId());
            }
            return null;
        });

        Optional<Pair<String, String>> result = dialog.showAndWait();

        result.ifPresent(pair -> {
            String courseId = pair.getKey();
            String teacherId = pair.getValue();

            if (courseId != null && !courseId.isEmpty()) {
                try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {

                    // Check how many teachers already assigned to this course
                    PreparedStatement countStmt = conn.prepareStatement(
                            "SELECT COUNT(*) AS teacher_count FROM teacher WHERE courseid = ?");
                    countStmt.setInt(1, Integer.parseInt(courseId));
                    ResultSet countRs = countStmt.executeQuery();

                    if (countRs.next()) {
                        int teacherCount = countRs.getInt("teacher_count");

                        if (teacherCount >= 2) {
                            JOptionPane.showMessageDialog(null, "Cannot assign: More than two teachers are already assigned to this course.");
                            return; // exit without adding
                        }
                    }

                    // Check if course exists and get regimentid
                    PreparedStatement checkStmt = conn.prepareStatement(
                            "SELECT regimentid FROM course WHERE courseid = ?");
                    checkStmt.setInt(1, Integer.parseInt(courseId));
                    ResultSet rs = checkStmt.executeQuery();

                    if (rs.next()) {
                        String regimentId = rs.getString("regimentid");

                        PreparedStatement insertStmt = conn.prepareStatement(
                                "INSERT INTO teacher (teacherid, qualification, courseid, regimentid) VALUES (?, ?, ?, ?)");
                        insertStmt.setInt(1, Integer.parseInt(teacherId));
                        insertStmt.setString(2, TeacherController.y); // Assume qualific is defined
                        insertStmt.setInt(3, Integer.parseInt(courseId));
                        insertStmt.setInt(4, Integer.parseInt(regimentId));
                        insertStmt.executeUpdate();

                        PreparedStatement insertSchedulableStmt = conn.prepareStatement(
                                "INSERT INTO schedulable (teacherid, courseid) VALUES (?, ?)");
                        insertSchedulableStmt.setInt(1, Integer.parseInt(teacherId));
                        insertSchedulableStmt.setInt(2, Integer.parseInt(courseId));
                        insertSchedulableStmt.executeUpdate();

                        teacher.setCourseId(courseId);
                        teacher.setRegimentId(regimentId);
                        teacher.setQualification(TeacherController.y);
                        teachView.refresh();

                        JOptionPane.showMessageDialog(null, "Teacher assigned to course successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Course ID not found!");
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                }
            }
        });
    }






    @FXML
    public void onHomeClick(MouseEvent mouseEvent) {
        refreshHome();
    }

    @FXML
    public void onViewTeacher(MouseEvent mouseEvent) {
        setAllFalse();
        viewTeachers.setVisible(true);
    }

    @FXML
    public void onViewStudent(MouseEvent mouseEvent) {
        setAllFalse();
        viewStudents.setVisible(true);

    }

    @FXML
    public void onAddCourse(MouseEvent mouseEvent) {
        setAllFalse();
        addCourse.setVisible(true);
    }

    @FXML
    public void onViewCourse(MouseEvent mouseEvent) {
        setAllFalse();
        viewCourses.setVisible(true);
    }

    @FXML
    public void onChangePassword(MouseEvent mouseEvent) {
        setAllFalse();
        changePassword.setVisible(true);


    }


    @FXML
    public void onLogoutClicked(MouseEvent mouseEvent) {
        setAllFalse();
        logOut.setVisible(true);
    }

    @FXML
    public void onAddRegiment(MouseEvent event) {
        setAllFalse();
        addReg.setVisible(true);
    }
    @FXML
    public void onSaveReg(MouseEvent mouseEvent) {
        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String user = "postgres";
            String password = "123456";
            String url = "jdbc:postgresql://localhost:5432/postgres";
            Connection con = DriverManager.getConnection(url, user, password);

            String regID = regimField.getText().trim();
            String numberOfLessons = lessonField.getText().trim();

            if (regID.isEmpty() || numberOfLessons.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled.");
                return;
            }

            // Check if regiment already exists
            String checkRegSql = "SELECT COUNT(*) FROM regiment WHERE regimentid = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkRegSql);
            checkStmt.setInt(1, Integer.parseInt(regID));
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            if (count > 0) {
                JOptionPane.showMessageDialog(null, "Regiment ID already exists.");
            } else {
                String insertSql = "INSERT INTO regiment (regimentid, numberoflessons) VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(insertSql);
                ps.setInt(1, Integer.parseInt(regID));
                ps.setInt(2, Integer.parseInt(numberOfLessons));
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Regiment added successfully.");


            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    public void onSaveCourse(MouseEvent mouseEvent) {
        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String user = "postgres";
            String password = "123456";
            String url = "jdbc:postgresql://localhost:5432/postgres";
            Connection con = DriverManager.getConnection(url, user, password);

            // Get field values
            String idStr = courseId.getText().trim();
            String type = courseType.getText().trim();
            String timeStr = courseTime.getText().trim();
            String capacityStr = courseCapacity.getText().trim();
            String country = courseCountry.getText().trim();
            String city = courseCity.getText().trim();
            String street = courseStreet.getText().trim();
            String mosque = mosqueName.getText().trim();
            String weeksStr = numberOfWeeks.getText().trim();
            String classesStr = classesPerWeek.getText().trim();
            String regimentStr = regimentId.getText().trim();

            String address = country + " " + city + " " + street;

            // Check for empty fields
            if (idStr.isEmpty() || type.isEmpty() || timeStr.isEmpty() || capacityStr.isEmpty() ||
                    country.isEmpty() || city.isEmpty() || street.isEmpty() ||
                    mosque.isEmpty() || weeksStr.isEmpty() || classesStr.isEmpty() || regimentStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled.");
                return;
            }

            // Parse and validate types
            int id, capacity, weeks, classes, regimentID;
            Time time;


            try {
                if (timeStr.matches("^\\d{2}:\\d{2}$")) {
                    timeStr += ":00"; // Add seconds if only HH:mm
                }

                time = java.sql.Time.valueOf(timeStr);
                id = Integer.parseInt(idStr);
                capacity = Integer.parseInt(capacityStr);
                weeks = Integer.parseInt(weeksStr);
                classes = Integer.parseInt(classesStr);
                regimentID = Integer.parseInt(regimentStr);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Invalid input format. Make sure dates, time, and numeric fields are correct.");
                return;
            }

            // Check if course ID already exists
            String checkSql = "SELECT COUNT(*) FROM course WHERE courseid = ?";
            PreparedStatement checkStmt = con.prepareStatement(checkSql);
            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(null, "Course ID already exists.");
            } else {
                // Insert course only, no schedulable insert here
                String insertCourseSql = "INSERT INTO course (courseid, coursecapacity, regionname, mosquename, regimentid, numberofweeks, coursetime, numberofclassesperweek, coursetype) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(insertCourseSql);
                ps.setInt(1, id);
                ps.setInt(2, capacity);
                ps.setString(3, address);
                ps.setString(4, mosque);
                ps.setInt(5, regimentID);
                ps.setInt(6, weeks);
                ps.setTime(7, time);
                ps.setInt(8, classes);
                ps.setString(9, type);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Course added successfully.");
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }




    @FXML
    public void onLogOut(MouseEvent mouseEvent) {
        try {
            // Close the current stage
            Stage currentStage = (Stage) ((Node) mouseEvent.getSource()).getScene().getWindow();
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


    public void onCancel(MouseEvent mouseEvent) {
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

            // 🔑 Replace with the actual logged-in user's username
            // e.g., "admin"

            // Step 1: Get current password from DB
            String checkSql = "SELECT userpassword FROM users WHERE username = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1,currentAdminName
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
                updatePs.setString(2, currentAdminName);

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
                resetDeleteColumnCellFactory();     // 👈 restore delete icons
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

    public void onSearchTeacher(MouseEvent mouseEvent) {
        String searchTerm = searchTeacher.getText();

        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            // If search is empty, reset to full list
            teachView.setItems(teacherList);
            return;
        }

        String lowerSearch = searchTerm.toLowerCase();

        // Filter teacherList with null-safe checks
        ObservableList<Teacher> filteredList = teacherList.filtered(teacher -> {
            String id = teacher.getId();
            String name = teacher.getName();
            String email = teacher.getEmail();
            String phone = teacher.getPhone();
            String courseId = teacher.getCourseId();
            String regimentId = teacher.getRegimentId();
            String qualification = teacher.getQualification();

            return (id != null && id.toLowerCase().contains(lowerSearch))
                    || (name != null && name.toLowerCase().contains(lowerSearch))
                    || (email != null && email.toLowerCase().contains(lowerSearch))
                    || (phone != null && phone.toLowerCase().contains(lowerSearch))
                    || (courseId != null && courseId.toLowerCase().contains(lowerSearch))
                    || (regimentId != null && regimentId.toLowerCase().contains(lowerSearch))
                    || (qualification != null && qualification.toLowerCase().contains(lowerSearch));
        });

        teachView.setItems(filteredList);
        searchTeacher.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.trim().isEmpty()) {
                teachView.setItems(teacherList);
                setupTeacherAddDeleteIcons();
            }
        });
    }

    private void setupTeacherAddDeleteIcons() {
        teacherAddDelete.setCellValueFactory(param -> null);
        teacherAddDelete.setCellFactory(col -> new TableCell<Teacher, Void>() {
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
                    Teacher teacher = getTableView().getItems().get(getIndex());
                    showAssignTeacherCourseDialog(teacher);
                });

                deleteIcon.setOnMouseClicked(event -> {
                    Teacher teacher = getTableView().getItems().get(getIndex());
                    int confirm = JOptionPane.showConfirmDialog(null, "Delete " + teacher.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        getTableView().getItems().remove(teacher);
                        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
                            PreparedStatement stmt = conn.prepareStatement("DELETE FROM users WHERE userid = ?");
                            stmt.setInt(1, Integer.parseInt(teacher.getId()));
                            stmt.executeUpdate();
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


    public void onPrintCLick(MouseEvent mouseEvent) {
        try {
            InputStream ins = getClass().getResourceAsStream("/reports/Teacher.jrxml");
            if (ins == null) {
                throw new FileNotFoundException("JRXML file not found in resources!");
            }

            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";
            Connection con = DriverManager.getConnection(url, user, password);


            JasperDesign jd = JRXmlLoader.load(ins);
            JasperReport jr = JasperCompileManager.compileReport(jd);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, con);

            JFrame frame = new JFrame("Teacher Report");
            frame.getContentPane().add(new JRViewer(jp));
            frame.pack();
            frame.setVisible(true);

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, ee.getMessage());
            ee.printStackTrace();
        }
    }

    public void onPrintStudent(MouseEvent mouseEvent) {
        try {
            InputStream ins = getClass().getResourceAsStream("/reports/Student.jrxml");
            if (ins == null) {
                throw new FileNotFoundException("JRXML file not found in resources!");
            }

            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";
            Connection con = DriverManager.getConnection(url, user, password);


            JasperDesign jd = JRXmlLoader.load(ins);
            JasperReport jr = JasperCompileManager.compileReport(jd);
            JasperPrint jp = JasperFillManager.fillReport(jr, null, con);

            JFrame frame = new JFrame("Student Report");
            frame.getContentPane().add(new JRViewer(jp));
            frame.pack();
            frame.setVisible(true);

        } catch (Exception ee) {
            JOptionPane.showMessageDialog(null, ee.getMessage());
            ee.printStackTrace();
        }
    }
}
