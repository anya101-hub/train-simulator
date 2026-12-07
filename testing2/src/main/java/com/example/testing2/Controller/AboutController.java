package com.example.testing2.Controller;

//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.scene.control.Button;
//import javafx.scene.Scene;
//import javafx.stage.Stage;
//
//public class AboutController {
//
//    @FXML
//    private Button closeBtn;
//
////    @FXML
////    void handleclose(ActionEvent event) {
////        Scene scene = closeBtn.getScene();
////        scene.getWindow().hide();
////    }
//@FXML
//void handleClose(){
//    Stage stage = (Stage) closeBtn.getScene().getWindow();
//    // do what you have to do
//    stage.close();
//}
//
//}

//package com.pa2.pa2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class AboutController {

    @FXML
    private Button closeBtn;

    @FXML
    void handleclose(){
        Stage stage = (Stage) closeBtn.getScene().getWindow();
        // do what you have to do
        stage.close();
    }

}
