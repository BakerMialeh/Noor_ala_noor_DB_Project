module org.example.yousef_baker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;
    requires jakarta.mail;
    requires java.desktop;
    requires jasperreports;
    requires org.apache.pdfbox;
    requires javafx.swing;
    requires javafx.media;


    opens org.example.yousef_baker to javafx.fxml;
    exports org.example.yousef_baker;
}