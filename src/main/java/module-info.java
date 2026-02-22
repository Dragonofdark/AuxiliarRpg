module com.mycompany.auxiliarrpg {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;


    opens com.mycompany.auxiliarrpg to javafx.fxml;
    opens com.mycompany.auxiliarrpg.controller to javafx.fxml;
    opens com.mycompany.auxiliarrpg.model to com.google.gson;
    exports com.mycompany.auxiliarrpg;
}