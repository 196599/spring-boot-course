module com.example.springbootweek1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.springbootweek1 to javafx.fxml;
    exports com.example.springbootweek1;
}