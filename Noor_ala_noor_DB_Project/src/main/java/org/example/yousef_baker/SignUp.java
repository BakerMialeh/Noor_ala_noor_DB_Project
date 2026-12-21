package org.example.yousef_baker;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class SignUp {
    @FXML
    private TextField EmailField;
    @FXML
    private TextField cityField;
    @FXML
    private TextField countryField;
    @FXML
    private TextField createPasswordField;
    @FXML
    private DatePicker dateOfBirthField;
    @FXML
    private TextField phoneNumberField;
    @FXML
    private DatePicker registrationDateField;
    @FXML
    private TextField rewritePasswordField;
    @FXML
    private ChoiceBox<String> roleField;
    @FXML
    private TextField streetField;
    @FXML
    private TextField userIDField;
    @FXML
    private TextField userNameField;
    @FXML
    private Button picture;
    @FXML
    private ImageView imageView;
    @FXML
    private TextArea teacherQualificationsField;

    @FXML
    private TextField visibleCreatePasswordField;
    @FXML
    private PasswordField createPasswordField1;
    private boolean passwordVisible = false;


    @FXML
    private PasswordField rewritePasswordField1;
    @FXML
    private TextField visibleRewritePasswordField;

    @FXML
    private ImageView hiddenEye;

    @FXML
    private ImageView iconEye;
    @FXML
    private ImageView eyeIcon;
    @FXML
    private ImageView hiddenIcon;



    private File selectedPhoto;

    public void initialize() {
        roleField.getItems().addAll("student", "teacher");
    }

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
    public void onSignUpClick(MouseEvent event) {
        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            String user = "postgres";
            String password = "123456";
            String url = "jdbc:postgresql://localhost:5432/postgres";
            Connection con = DriverManager.getConnection(url, user, password);

            String userName = userNameField.getText();
            String userID = userIDField.getText().toString();
            String email = EmailField.getText();
            String createPassword = createPasswordField1.getText();
            String rewritePassword = rewritePasswordField1.getText();
            if (!createPassword.equals(rewritePassword)) {
                JOptionPane.showMessageDialog(null, "Passwords do not match. Please re-enter.");
                return;
            }

            String role = roleField.getValue();
            String phoneNumber = phoneNumberField.getText();
            String country = countryField.getText();
            String city = cityField.getText();
            String street = streetField.getText();
            LocalDate dateOfBirth = dateOfBirthField.getValue();
            LocalDate registrationDate = registrationDateField.getValue();
            String address = country + " " + city + " " + street;

            String checkUserExistSql = "SELECT COUNT(*) FROM users WHERE userid = ?";
            PreparedStatement checkUserStmt = con.prepareStatement(checkUserExistSql);
            checkUserStmt.setInt(1, Integer.parseInt(userID));
            ResultSet rs = checkUserStmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            if (count > 0) {
                JOptionPane.showMessageDialog(null, "UserID already exists. Please choose a different one.");
            } else {
                String sqlstmt = "INSERT INTO users (userid, username, email, userpassword, role, registerationdate, dateofbirth, placeofresidence, photo, phonenumber) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sqlstmt);
                ps.setInt(1, Integer.parseInt(userID));
                ps.setString(2, userName);
                ps.setString(3, email);
                ps.setString(4, createPassword);
                ps.setString(5, role);
                ps.setObject(6, registrationDate);
                ps.setObject(7, dateOfBirth);
                ps.setString(8, address);
                if (selectedPhoto != null) {
                    FileInputStream fis = new FileInputStream(selectedPhoto);
                    ps.setBinaryStream(9, fis, (int) selectedPhoto.length());
                } else {
                    ps.setNull(9, java.sql.Types.BINARY);
                }
                ps.setString(10, phoneNumber);
                ps.executeUpdate();

                if ("teacher".equals(role)) {
                    String insertTeacherPhoneSQL = "INSERT INTO teacher_phone (teacherid, phonenumber) VALUES (?, ?)";
                    PreparedStatement teacherPhoneStmt = con.prepareStatement(insertTeacherPhoneSQL);
                    teacherPhoneStmt.setInt(1, Integer.parseInt(userID));
                    teacherPhoneStmt.setString(2, phoneNumber);
                    teacherPhoneStmt.executeUpdate();
                    teacherPhoneStmt.close();
                }

                con.close();
                JOptionPane.showMessageDialog(null, "Added User Successfully");


                FXMLLoader loader;
                Parent root;
                Stage stage = new Stage();
                switch (role) {
                    case "student" -> {
                        loader = new FXMLLoader(HelloApplication.class.getResource("stu.fxml"));
                        root = loader.load();
                        StudentController temp = loader.getController();
                        temp.data(userName , userID ,selectedPhoto);

                        stage.setScene(new Scene(root));
                        stage.show();

                        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                        currentStage.close();
                    }
                    case "teacher" -> {
                        if (userID.equals("1") || userID.equals("2")) {
                            loader = new FXMLLoader(HelloApplication.class.getResource("admin.fxml"));
                            root = loader.load();
                            HelloController temp = loader.getController();
                            temp.dataAdmin(userName ,selectedPhoto);
                            temp.dataqual(teacherQualificationsField.getText());
                            stage.setScene(new Scene(root));
                            stage.show();

                            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            currentStage.close();
                        } else {
                            loader = new FXMLLoader(HelloApplication.class.getResource("teacher.fxml"));
                            root = loader.load();
                            TeacherController temp = loader.getController();
                            temp.data(userName ,selectedPhoto);
                            temp.qual(teacherQualificationsField.getText());
                            stage.setScene(new Scene(root));
                            stage.show();

                            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                            currentStage.close();
                        }
                    }
                    default -> throw new IllegalStateException("Unexpected value: " + role);
                }


            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }

    @FXML
    void onLoginLinkClicked(MouseEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("log.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            ((Stage)((Node)event.getSource()).getScene().getWindow()).close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString());
        }
    }
    @FXML
    private void onEyeAppear(MouseEvent mouseEvent) {
        if (createPasswordField1 == null || visibleCreatePasswordField == null) {
            System.err.println("Error: Password fields are not properly initialized!");
            return;
        }

        passwordVisible = !passwordVisible;

        if (passwordVisible) {
            // Prepare visiblePasswordField before showing it
            visibleCreatePasswordField.setText(createPasswordField1.getText());
            visibleCreatePasswordField.positionCaret(visibleCreatePasswordField.getText().length());

            // Hide passwordField first, then show visiblePasswordField
            createPasswordField1.setVisible(false);
            createPasswordField1.setManaged(false);
            iconEye.setVisible(false);
            iconEye.setManaged(false);
            hiddenEye.setVisible(true);
            hiddenEye.setManaged(true);
            visibleCreatePasswordField.setVisible(true);
            visibleCreatePasswordField.setManaged(true);

        } else {
            // Prepare passwordField before showing it
            createPasswordField1.setText(visibleCreatePasswordField.getText());
            createPasswordField1.positionCaret(createPasswordField1.getText().length());

            // Hide visiblePasswordField first, then show passwordField
            visibleCreatePasswordField.setVisible(false);
            visibleCreatePasswordField.setManaged(false);
            iconEye.setVisible(true);
            iconEye.setManaged(true);
            hiddenEye.setVisible(false);
            hiddenEye.setManaged(false);
            createPasswordField1.setVisible(true);
            createPasswordField1.setManaged(true);
        }
    }

    @FXML
    private void onEyeAppear1(MouseEvent mouseEvent) {
       if (rewritePasswordField1 == null || visibleCreatePasswordField == null) {
            System.err.println("Error: Password fields are not properly initialized!");
            return;
        }

        passwordVisible = !passwordVisible;

        if (passwordVisible) {
            // Prepare visiblePasswordField before showing it
            visibleRewritePasswordField.setText(rewritePasswordField1.getText());
            visibleRewritePasswordField.positionCaret(visibleRewritePasswordField.getText().length());

            // Hide passwordField first, then show visiblePasswordField
            rewritePasswordField1.setVisible(false);
            rewritePasswordField1.setManaged(false);
            eyeIcon.setVisible(false);
            eyeIcon.setManaged(false);
            hiddenIcon.setVisible(true);
            hiddenIcon.setManaged(true);
            visibleRewritePasswordField.setVisible(true);
            visibleRewritePasswordField.setManaged(true);

        } else {
            // Prepare passwordField before showing it
            rewritePasswordField1.setText(visibleRewritePasswordField.getText());
            rewritePasswordField1.positionCaret(rewritePasswordField1.getText().length());

            // Hide visiblePasswordField first, then show passwordField
            visibleRewritePasswordField.setVisible(false);
            visibleRewritePasswordField.setManaged(false);
            eyeIcon.setVisible(true);
            eyeIcon.setManaged(true);
            hiddenIcon.setVisible(false);
            hiddenIcon.setManaged(false);
            rewritePasswordField1.setVisible(true);
            rewritePasswordField1.setManaged(true);
        }
    }

}