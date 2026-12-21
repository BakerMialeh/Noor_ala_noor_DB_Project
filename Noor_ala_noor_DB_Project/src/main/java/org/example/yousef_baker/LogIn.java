package org.example.yousef_baker;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;


import java.io.File;
import java.io.FileOutputStream;
import java.sql.*;
import java.util.Properties;
import java.util.Random;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import javax.swing.*;
import javafx.scene.image.ImageView;


public class LogIn {

    @FXML
    private TextField userIDField;

    @FXML
    private TextField passwordField;

    @FXML
    private AnchorPane ChangePasswordPane;

    @FXML
    private TextField WreriteNewPassword;

    @FXML
    private Button backToLogin;

    @FXML
    private AnchorPane confirmUserInfoPane;

    @FXML
    private TextField emailField;

    @FXML
    private TextField enterNewPassword;

    @FXML
    private AnchorPane mainLogIn;

    @FXML
    private TextField userIDField1;


    @FXML
    private TextField visiblePasswordField;

    @FXML
    private ImageView eyeIcon;

    @FXML
    private ImageView hiddenIcon;

    public static String S;

    private boolean passwordVisible = false;

    private String generatedCode;
    private String tempEmail;

    public static String tech;

    void setAllFalse() {
        ChangePasswordPane.setVisible(false);
        confirmUserInfoPane.setVisible(false);
        mainLogIn.setVisible(false);
        backToLogin.setVisible(false);
    }

    public void initialize() {
        setAllFalse();
        mainLogIn.setVisible(true);
    }

    @FXML
    public void onLoginClick(MouseEvent event) {
        String dbUser = "postgres";
        String dbPassword = "123456";
        String url = "jdbc:postgresql://localhost:5432/postgres";

        String enteredUserID = userIDField.getText();
        String enteredPassword = passwordField.getText();

        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            Connection con = DriverManager.getConnection(url, dbUser, dbPassword);

            String sql = "SELECT * FROM users WHERE userid = ? AND userpassword = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(enteredUserID));
            ps.setString(2, enteredPassword);
            S = enteredUserID;
            tech=enteredUserID;

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                String userName = rs.getString("username");

                // Load photo from DB
                byte[] photoBytes = rs.getBytes("photo");
                File photoFile = null;

                if (photoBytes != null && photoBytes.length > 0) {
                    photoFile = File.createTempFile("user_photo_" + enteredUserID, ".png");
                    try (FileOutputStream fos = new FileOutputStream(photoFile)) {
                        fos.write(photoBytes);
                    }
                    photoFile.deleteOnExit();
                }

                FXMLLoader loader;
                Parent root;
                Stage stage = new Stage();

                switch (role) {
                    case "student" -> {
                        loader = new FXMLLoader(HelloApplication.class.getResource("stu.fxml"));
                        root = loader.load();
                        StudentController controller = loader.getController();
                        S=enteredUserID;
                        controller.dataLogIn(userName, enteredUserID);
                        controller.dataID(enteredUserID);
                        controller.dataPhoto(photoFile);
                    }
                    case "teacher" -> {
                        if (enteredUserID.equals("1") || enteredUserID.equals("2")) {
                            loader = new FXMLLoader(HelloApplication.class.getResource("admin.fxml"));
                            root = loader.load();
                            HelloController controller = loader.getController();
                            controller.dataAdmin(userName, photoFile);

                        } else {
                            loader = new FXMLLoader(HelloApplication.class.getResource("teacher.fxml"));
                            root = loader.load();
                            TeacherController controller = loader.getController();
                            controller.dataTeacher(userName, photoFile);
                            controller.dato(userIDField);
                            controller.setTeacherUserId(Integer.parseInt(enteredUserID));

                        }
                    }
                    default -> throw new IllegalStateException("Unexpected value: " + role);
                }

                stage.setScene(new Scene(root));
                stage.show();
                ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();

            } else {
                JOptionPane.showMessageDialog(null, "Invalid ID or password.");
            }

            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            e.printStackTrace();
        }

    }

    @FXML
    public void onSignupLinkClicked(MouseEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("sign.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

            ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    @FXML
    public void onSendCode(MouseEvent event) {
        String userEmail = emailField.getText();
        if (userEmail == null || userEmail.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please enter your email.");
            return;
        }

        String dbUser = "postgres";
        String dbPassword = "123456";
        String url = "jdbc:postgresql://localhost:5432/postgres";

        try {
            Connection con = DriverManager.getConnection(url, dbUser, dbPassword);

            String sql = "SELECT * FROM users WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, userEmail);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                generatedCode = String.valueOf(new Random().nextInt(899999) + 100000);
                tempEmail = userEmail;

                sendEmail(userEmail, "Password Reset Code", "Your verification code is: " + generatedCode);
                JOptionPane.showMessageDialog(null, "Verification code sent to your email.");

                // Show dialog for user to enter the code
                TextInputDialog dialog = new TextInputDialog();
                dialog.setTitle("Verification");
                dialog.setHeaderText("Enter the verification code sent to your email:");
                dialog.setContentText("Code:");

                dialog.showAndWait().ifPresent(inputCode -> {
                    if (inputCode.equals(generatedCode)) {
                        JOptionPane.showMessageDialog(null, "Code verified successfully.");
                        setAllFalse();
                        ChangePasswordPane.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect verification code.");
                    }
                });

            } else {
                JOptionPane.showMessageDialog(null, "Email not found.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    private void sendEmail(String to, String subject, String text) throws MessagingException {
        final String fromEmail = "yousefhajeer384@gmail.com";
        final String password = "vcfu ezot uycx upzx";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });
        Message msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress(fromEmail));
        msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        msg.setSubject(subject);
        msg.setText(text);

        Transport.send(msg);
    }

    @FXML
    public void onForgetPassword(MouseEvent event) {
        setAllFalse();
        backToLogin.setVisible(true);
        confirmUserInfoPane.setVisible(true);
    }

    @FXML
    public void onBackLogin(MouseEvent event) {
        setAllFalse();
        mainLogIn.setVisible(true);
    }

    @FXML
    public void onChangePass(MouseEvent mouseEvent) {
        String newPassword = enterNewPassword.getText();
        String rewritePassword = WreriteNewPassword.getText();

        if (newPassword.isBlank() || rewritePassword.isBlank()) {
            JOptionPane.showMessageDialog(null, "Please fill in all password fields.");
            return;
        }

        if (!newPassword.equals(rewritePassword)) {
            JOptionPane.showMessageDialog(null, "Passwords do not match.");
            return;
        }

        String dbUser = "postgres";
        String dbPassword = "123456";
        String url = "jdbc:postgresql://localhost:5432/postgres";

        try {
            Connection con = DriverManager.getConnection(url, dbUser, dbPassword);

            String sql = "UPDATE users SET userpassword = ? WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setString(2, tempEmail);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Password changed successfully.");
                // Go back to login pane
                setAllFalse();
                mainLogIn.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Failed to update password. User not found.");
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }

    @FXML
    private void onEyeAppear(MouseEvent mouseEvent) {
        if (passwordField == null || visiblePasswordField == null) {
            System.err.println("Error: Password fields are not properly initialized!");
            return;
        }

        passwordVisible = !passwordVisible;

        if (passwordVisible) {
            // Prepare visiblePasswordField before showing it
            visiblePasswordField.setText(passwordField.getText());
            visiblePasswordField.positionCaret(visiblePasswordField.getText().length());

            // Hide passwordField first, then show visiblePasswordField
            passwordField.setVisible(false);
            passwordField.setManaged(false);
            eyeIcon.setVisible(false);
            eyeIcon.setManaged(false);
            hiddenIcon.setVisible(true);
            hiddenIcon.setManaged(true);
            visiblePasswordField.setVisible(true);
            visiblePasswordField.setManaged(true);

        } else {
            // Prepare passwordField before showing it
            passwordField.setText(visiblePasswordField.getText());
            passwordField.positionCaret(passwordField.getText().length());

            // Hide visiblePasswordField first, then show passwordField
            visiblePasswordField.setVisible(false);
            visiblePasswordField.setManaged(false);
            eyeIcon.setVisible(true);
            eyeIcon.setManaged(true);
            hiddenIcon.setVisible(false);
            hiddenIcon.setManaged(false);
            passwordField.setVisible(true);
            passwordField.setManaged(true);


        }
    }


}


