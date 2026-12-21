package org.example.yousef_baker;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.swing.*;
import javafx.scene.media.AudioClip;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.shape.Rectangle;

import static org.example.yousef_baker.LogIn.S;


public class StudentController {
    @FXML private Pane homeStudent, changePassword, detailsStudent, studentLogOut, viewCourse;
    @FXML private Text studentName, studentID, studentName1;
    @FXML private ImageView selectedImage;
    @FXML private TextField newPassStudent, currentPassStudent;
    @FXML private ScrollPane scrollPane;
    @FXML private VBox cardContainer;
    @FXML private PieChart pieChart;
    @FXML private BarChart<String, Number> barChart;
    @FXML private Text courseID;
    @FXML private Text regimentID;
    @FXML private Text dynamicTimer;  // Add this in FXML
    @FXML
    private Text dynamicCurrentPart;

    @FXML
    private ImageView pdfImageView;

    @FXML
    private Pane pdffff;
    @FXML
    private TableView<RecitationDisplay> viewGrades;
    @FXML
    private Button nextPageButton;

    @FXML
    private Button prevPageButton;

    @FXML
    private TableColumn<RecitationDisplay, String> presenceCol;

    @FXML
    private TableColumn<RecitationDisplay, String> partCol;

    @FXML
    private TableColumn<RecitationDisplay, String> gradesCol;

    @FXML
    private TableColumn<RecitationDisplay, String> recCol;

    private ObservableList<RecitationDisplay> recitationList = FXCollections.observableArrayList();


    private PDDocument document;
    private PDFRenderer pdfRenderer;
    private int currentPage = 0;
    private int totalPages = 0;

    private Timeline countdownTimeline;

    private AudioClip clickSound = new AudioClip(getClass().getResource("/sounds/click.mp4").toString());

    private String x ;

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
    private Pane updatedPane;
    @FXML
    private TextField updatePhoneNumber;
    @FXML
    private DatePicker updateRegisterationDate;
    @FXML
    private TextField searchRecitation;

    @FXML
    public void initialize() {
        setAllFalse();
        recCol.setCellValueFactory(cellData -> cellData.getValue().recProperty());
        partCol.setCellValueFactory(cellData -> cellData.getValue().partProperty());
        gradesCol.setCellValueFactory(cellData -> cellData.getValue().gradeProperty());
        presenceCol.setCellValueFactory(cellData -> cellData.getValue().presenceProperty());

        recitationList.clear();

        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123456";

            Connection connection = DriverManager.getConnection(url, user, password);

            String checkStudentQuery = "SELECT 1 FROM student WHERE studentid = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkStudentQuery);
            if (S == null || S.trim().isEmpty()) {
                System.out.println("Student ID (S) is null or empty.");
                return;
            }
            checkStmt.setInt(1, Integer.parseInt(S));
            ResultSet checkResult = checkStmt.executeQuery();

            if (!checkResult.next()) {
                // Student does not exist, don't populate the table
                System.out.println("Student ID does not exist in the student table.");
                connection.close();
                return;
            }

            String query = """
            SELECT 
                r.recitationid,
                r.surahname,
                r.versebegin,
                r.verseend,
                r.partname,
                g.garde AS grade,
                g.presencestatus AS presence
            FROM recitation r
            INNER JOIN grades g ON r.recitationid = g.recitationid
            WHERE g.studentid = ?
        """;

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(S));
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String recitationId = String.valueOf(resultSet.getInt("recitationid"));
                String surahName = resultSet.getString("surahname");
                String verseBegin = resultSet.getString("versebegin");
                String verseEnd = resultSet.getString("verseend");
                String partName = resultSet.getString("partname");
                String grade = resultSet.getString("grade");
                String presence = resultSet.getString("presence");

                String rec = "";
                if (surahName != null && verseBegin != null && verseEnd != null) {
                    rec = surahName + " " + verseBegin + "_" + verseEnd;
                }

                RecitationDisplay recitationDisplay = new RecitationDisplay(
                        rec,
                        partName,
                        grade ,
                        presence
                );
                System.out.println("Loaded: " + recitationId + ", " + rec);
                recitationList.add(recitationDisplay);
            }

            viewGrades.setItems(recitationList);
            System.out.println("Student ID parameter S = " + S);

            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        detailsStudent.setVisible(true);
    }
    public void onSearchRecitation() {
        String keyword = searchRecitation.getText().toLowerCase().trim();

        if (keyword.isEmpty()) {
            viewGrades.setItems(recitationList);
            return;
        }

        ObservableList<RecitationDisplay> filteredList = recitationList.filtered(rec ->
                (rec.getRec() != null && rec.getRec().toLowerCase().contains(keyword)) ||
                        (rec.getPart() != null && rec.getPart().toLowerCase().contains(keyword)) ||
                        (rec.getGrade() != null && rec.getGrade().toLowerCase().contains(keyword)) ||
                        (rec.getPresence() != null && rec.getPresence().toLowerCase().contains(keyword))
        );

        viewGrades.setItems(filteredList);
        searchRecitation.textProperty().addListener((observable, oldValue, newValue) -> {
            onSearchRecitation();
        });

    }


    private void setAllFalse() {
        detailsStudent.setVisible(false);
        changePassword.setVisible(false);
        studentLogOut.setVisible(false);
        scrollPane.setVisible(false);
        viewCourse.setVisible(false);
        pdffff.setVisible(false);
        updatedPane.setVisible(false);
    }

    public void setData(String userName, String userID, File userPhoto) {
        studentName.setText(userName);
        studentID.setText(userID);
        studentName1.setText(userName);
        if (userPhoto != null && userPhoto.exists()) {
            selectedImage.setImage(new Image(userPhoto.toURI().toString()));
        }
    }


    @FXML
    public void onChangePassworClick(MouseEvent mouseEvent) {

        setAllFalse();
        changePassword.setVisible(true);


    }


    @FXML
    public void onLogOutClick(MouseEvent mouseEvent) {
        setAllFalse();
        studentLogOut.setVisible(true);


    }

    @FXML
    public void onHomeClick(MouseEvent mouseEvent) {
        setAllFalse();
        scrollPane.setVisible(false);
        detailsStudent.setVisible(true);
        String currentStudentIdStr = S;
        int currentStudentId;
        try {
            currentStudentId = Integer.parseInt(currentStudentIdStr);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Invalid student ID.");
            return;
        }

        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            String checkSql = "SELECT courseid FROM student WHERE studentid = ?";
            int joinedCourseId = -1;
            try (PreparedStatement stmt = conn.prepareStatement(checkSql)) {
                stmt.setInt(1, currentStudentId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        joinedCourseId = rs.getInt("courseid");

                    }

                }

            }
            if (joinedCourseId != -1) {
                scrollPane.setVisible(false);
                detailsStudent.setVisible(true);
                startCountdown(joinedCourseId);
                return;
            }

            scrollPane.setVisible(true);
            scrollPane.setFitToWidth(true);
            displayCourses(conn);  // <-- use the extracted method here

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading courses.");
        }


    }
    private void startCountdown(int courseId) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {

            String sql = "SELECT coursetime FROM course WHERE courseid = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, courseId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        Time courseTime = rs.getTime("coursetime");

                        if (courseTime == null) {
                            dynamicTimer.setText("Course time not set.");
                            return;
                        }

                        // Convert TIME to LocalTime
                        LocalTime courseLocalTime = courseTime.toLocalTime().minusHours(12);

                        // Stop any existing timeline
                        if (countdownTimeline != null) {
                            countdownTimeline.stop();
                        }

                        // Create new timeline that updates every second
                        countdownTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
                            LocalTime now = LocalTime.now();
                          {
                                // Calculate time remaining
                              long secondsUntil = courseLocalTime.toSecondOfDay() - now.toSecondOfDay();// Handle case where course time is next day
                              if (secondsUntil < 0) {
                                  secondsUntil += 86400; // Add 24 hours in seconds
                              }

                                long days = secondsUntil / 86400;
                                long hours = (secondsUntil % 86400) / 3600;
                                long minutes = (secondsUntil % 3600) / 60;
                                long seconds = secondsUntil % 60;

                                if (days > 0) {
                                    dynamicTimer.setText(String.format("Course starts in: %d days %02d:%02d:%02d",
                                            days, hours, minutes, seconds));
                                } else {
                                    dynamicTimer.setText(String.format("%02d:%02d:%02d",
                                            hours, minutes, seconds));
                                }
                            }
                        }));

                        countdownTimeline.setCycleCount(Timeline.INDEFINITE);
                        countdownTimeline.play();
                    } else {
                        dynamicTimer.setText("Course not found.");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            dynamicTimer.setText("Database error.");
        }
    }

    public void dataLogIn(String userName, String userID) {
        studentName.setText(userName);
        studentID.setText(userID);
        studentName1.setText(userName);
    }

    public void data(String userName, String userID, File userPhoto) {
        setData(userName, userID, userPhoto);
    }

    public void dataPhoto(File userPhoto) {
        if (userPhoto != null && userPhoto.exists()) {
            selectedImage.setImage(new Image(userPhoto.toURI().toString()));
        }
    }

    @FXML
    void onLogOutStudent(MouseEvent event) {

        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close();

            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("log.fxml"));
            Parent root = fxmlLoader.load();

            Stage newStage = new Stage();
            newStage.setTitle("Login");
            newStage.setScene(new Scene(root));
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void onCancelStudent(MouseEvent event) {
        initialize();
    }

    public void onSaveChangeStudent(MouseEvent mouseEvent) {

        String currPassword = currentPassStudent.getText();
        String newPassword = newPassStudent.getText();

        if (newPassword.isBlank() || currPassword.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields.");
            return;
        }

        try (Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            String checkSql = "SELECT userpassword FROM users WHERE username = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, studentName.getText());
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                String dbPasswordValue = rs.getString("userpassword");

                if (!Objects.equals(dbPasswordValue, currPassword)) {
                    JOptionPane.showMessageDialog(null, "Current password is incorrect.");
                    return;
                }

                String updateSql = "UPDATE users SET userpassword = ? WHERE username = ?";
                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setString(1, newPassword);
                updatePs.setString(2, studentName.getText());

                int rowsUpdated = updatePs.executeUpdate();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(null, "Password changed successfully.");
                    currentPassStudent.setText("");
                    newPassStudent.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update password.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "User not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }

    }

    public void dataID(String enteredUserID) {
    x = enteredUserID ;
    }

    public void onCoursesClick(MouseEvent mouseEvent) {

        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
            scrollPane.setVisible(true);
            detailsStudent.setVisible(false);
            displayCourses(conn);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading courses.");
        }
    }
    private void displayCourses(Connection conn) throws SQLException {
        setAllFalse();
        scrollPane.setVisible(true);

        int currentStudentId = Integer.parseInt(studentID.getText()); // Get current student id

        // Check if the student already joined a course
        String checkSql = "SELECT courseid FROM student WHERE studentid = ?";
        Integer joinedCourseId = null;
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, currentStudentId);
            try (ResultSet rsCheck = checkStmt.executeQuery()) {
                if (rsCheck.next()) {
                    joinedCourseId = rsCheck.getInt("courseid");
                }
            }
        }

        String sql = """
        SELECT c.courseid, c.coursetype, c.coursecapacity, COUNT(s.studentid) AS student_count
        FROM course c
        LEFT JOIN student s ON c.courseid = s.courseid
        GROUP BY c.courseid, c.coursetype, c.coursecapacity
    """;

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            cardContainer.getChildren().clear();
            cardContainer.setSpacing(23);

            while (rs.next()) {
                int courseId = rs.getInt("courseid");
                String type = rs.getString("coursetype");
                int capacity = rs.getInt("coursecapacity");
                int studentCount = rs.getInt("student_count");

                VBox card = new VBox(15);
                card.setPadding(new Insets(15));
                card.setStyle("-fx-background-color: #2a2a2a; -fx-background-radius: 10;");
                card.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.6)));

                Label idLabel = new Label("Course ID: " + courseId);
                Label typeLabel = new Label("Type: " + type);
                Label studentLabel = new Label("Number Of Students: " + studentCount);
                Label capacityLabel = new Label("Capacity: " + capacity);

                for (Label label : new Label[]{idLabel, typeLabel, studentLabel, capacityLabel}) {
                    label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
                    label.setTextFill(Color.web("#ffffe5"));
                }

                Button joinButton = new Button("Join Course");
                joinButton.setStyle("-fx-background-color: #2e9963; -fx-text-fill: white; -fx-font-weight: bold;");
                joinButton.setCursor(Cursor.HAND);

                // Disable join button if student already joined a course (any course)
                if (joinedCourseId != null) {
                    joinButton.setDisable(true);
                    joinButton.setText("Already Joined");
                }

                joinButton.setOnAction(e -> {
                    try (Connection joinConn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456")) {
                        // Double check if student is already enrolled
                        String verifySql = "SELECT courseid FROM student WHERE studentid = ?";
                        try (PreparedStatement verifyStmt = joinConn.prepareStatement(verifySql)) {
                            verifyStmt.setInt(1, currentStudentId);
                            try (ResultSet verifyRs = verifyStmt.executeQuery()) {
                                if (verifyRs.next()) {
                                    JOptionPane.showMessageDialog(null, "You already joined a course and cannot join another.");
                                    return;
                                }
                            }
                        }

                        String regimentSql = "SELECT regimentid FROM course WHERE courseid = ?";
                        int regimentId = -1;
                        try (PreparedStatement regimentStmt = joinConn.prepareStatement(regimentSql)) {
                            regimentStmt.setInt(1, courseId);
                            try (ResultSet regimentRs = regimentStmt.executeQuery()) {
                                if (regimentRs.next()) {
                                    regimentId = regimentRs.getInt("regimentid");
                                } else {
                                    JOptionPane.showMessageDialog(null, "Course not found for regimentid");
                                    return;
                                }
                            }
                        }

                        String insertSql = "INSERT INTO student (studentid, courseid, regimentid) VALUES (?, ?, ?)";
                        try (PreparedStatement insertStmt = joinConn.prepareStatement(insertSql)) {
                            insertStmt.setInt(1, currentStudentId);
                            insertStmt.setInt(2, courseId);
                            insertStmt.setInt(3, regimentId);
                            int rows = insertStmt.executeUpdate();
                            if (rows > 0) {
                                JOptionPane.showMessageDialog(null, "Successfully joined course.");
                                scrollPane.setVisible(false);
                                detailsStudent.setVisible(true);
                                startCountdown(courseId);
                            }
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, "Error joining course: " + ex.getMessage());
                    }
                });

                card.getChildren().addAll(idLabel, typeLabel, studentLabel, capacityLabel, joinButton);
                cardContainer.getChildren().add(card);
            }
        }
    }


    public void onQuraanClick(MouseEvent mouseEvent) {
        setAllFalse();
        pdffff.setVisible(true);
        try (InputStream pdfStream = getClass().getResourceAsStream("/quraan.pdf")) {
            if (pdfStream == null) {
                System.out.println("PDF file not found!");
                return;
            }
            document = PDDocument.load(pdfStream);
            pdfRenderer = new PDFRenderer(document);
            totalPages = document.getNumberOfPages();

            // Display the first page initially
            showPage(0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showPage(int pageIndex) {
        try {
            if (pageIndex < 0 || pageIndex >= totalPages) return;

            BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(pageIndex, 150);
            Image image = SwingFXUtils.toFXImage(bufferedImage, null);
            pdfImageView.setImage(image);

            // Set scale first
            pdfImageView.setScaleX(1.5);
            pdfImageView.setScaleY(1.5);

            // Now set clip according to scaled size
            double clipWidth = 385 * 1;  // match your scaleX
            double clipHeight = 329 * 1; // match your scaleY

            Rectangle clip = new Rectangle(clipWidth, clipHeight);
            clip.setArcWidth(20);
            clip.setArcHeight(20);
            pdfImageView.setClip(clip);

            // Optional border style with matching radius
            pdfImageView.setStyle(
                    "-fx-border-color: black; " +
                            "-fx-border-width: 2; " +
                            "-fx-border-radius: 20; " +
                            "-fx-background-radius: 20;"
            );

            currentPage = pageIndex;
            prevPageButton.setDisable(currentPage == 0);
            nextPageButton.setDisable(currentPage == totalPages - 1);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }





    private void showPageWithFlip(int pageIndex, boolean forward) {
        if (pageIndex < 0 || pageIndex >= totalPages) return;

        try {
            BufferedImage bufferedImage = pdfRenderer.renderImageWithDPI(pageIndex, 150);
            Image newImage = SwingFXUtils.toFXImage(bufferedImage, null);

            RotateTransition rotateOut = new RotateTransition(Duration.millis(500), pdfImageView);
            rotateOut.setAxis(Rotate.Y_AXIS);
            rotateOut.setFromAngle(0);
            rotateOut.setToAngle(forward ? 90 : -90);

            rotateOut.setOnFinished(e -> {
                pdfImageView.setImage(newImage);
                pdfImageView.setScaleX(1.5);
                pdfImageView.setScaleY(1.5);

                // Set clip after flip
                double clipWidth = 385;
                double clipHeight = 329;
                Rectangle clip = new Rectangle(clipWidth, clipHeight);
                clip.setArcWidth(20);
                clip.setArcHeight(20);
                pdfImageView.setClip(clip);

                // Optional border style
                pdfImageView.setStyle(
                        "-fx-border-color: black; " +
                                "-fx-border-width: 2; " +
                                "-fx-border-radius: 20; " +
                                "-fx-background-radius: 20;"
                );

                RotateTransition rotateIn = new RotateTransition(Duration.millis(400), pdfImageView);
                rotateIn.setAxis(Rotate.Y_AXIS);
                rotateIn.setFromAngle(forward ? -90 : 90);
                rotateIn.setToAngle(0);
                rotateIn.play();
            });

            rotateOut.play();
            clickSound.play();

            currentPage = pageIndex;
            prevPageButton.setDisable(currentPage == 0);
            nextPageButton.setDisable(currentPage == totalPages - 1);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    @FXML
    public void onNextPageClicked(MouseEvent event) {
        if (currentPage < totalPages - 1) {
            showPageWithFlip(currentPage + 1, true);
        }
    }

    @FXML
    public void onPrevPageClicked(MouseEvent event) {
        if (currentPage > 0) {
            showPageWithFlip(currentPage - 1, false);
        }
    }


    // Remember to close the document when no longer needed
    public void closeDocument() {
        try {
            if (document != null) {
                document.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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

            stmt.setInt(8, Integer.parseInt(studentID.getText()));

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("User updated successfully!");
                if (selectedPhoto != null) {
                    selectedImage.setImage(new Image(selectedPhoto.toURI().toString()));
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


    public void onPirofileClicked(MouseEvent mouseEvent) {
        setAllFalse();
        updatedPane.setVisible(true);
        String query = """
    SELECT username, email, phonenumber, dateofbirth, registerationdate, photo, placeofresidence
    FROM users
    WHERE userid = ?
""";
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "123456");
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1,  Integer.parseInt(studentID.getText()));
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                updateName.setText(rs.getString("username"));
                updateEmail.setText(rs.getString("email"));
                updatePhoneNumber.setText(rs.getString("phonenumber"));
                updateDateOfBirth.setValue(rs.getDate("dateofbirth").toLocalDate());
                updateRegisterationDate.setValue(rs.getDate("registerationdate").toLocalDate());

                String address = rs.getString("placeofresidence");
                System.out.println("Address from DB: '" + address + "'");  // Debug print

                if (address != null && !address.isEmpty()) {
                    String[] parts;
                    if (address.contains(",")) {
                        parts = address.split(",\\s*");
                    } else {
                        parts = address.split("\\s+");
                    }
                    System.out.println("Parts length: " + parts.length);
                    for (int i = 0; i < parts.length; i++) {
                        System.out.println("Part " + i + ": " + parts[i]);
                    }
                    updateCountry.setText(parts.length > 0 ? parts[0] : "");
                    updateCity.setText(parts.length > 1 ? parts[1] : "");
                    updateStreet.setText(parts.length > 2 ? parts[2] : "");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
}

    }
}
