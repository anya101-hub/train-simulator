package com.example.testing2.Controller;
import com.example.testing2.Model.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class HelloController {

        @FXML
        private TextField IDBtn;

        @FXML
        private Hyperlink aboutmeLink;

        @FXML
        private Button addtrainBtn;

        @FXML
        private TextField enterIDTF;

        @FXML
        private TextField fileName;

        @FXML
        private TextArea journeyTxtarea;

        @FXML
        private Label linemonitorLbl;

        @FXML
        private TextArea linemonitorTA;

        @FXML
        private Button loadBtn;

        @FXML
        private Button monitorBtn;

        @FXML
        private Label mrtlineLbl;

        @FXML
        private Button removeBtn;

        @FXML
        private Button resetBtn;

        @FXML
        private TextField searchTF;

        @FXML
        private TextArea showtrainsTF;

        @FXML
        private TextField statusBtn;

        @FXML
        private Button tickBtn;

        @FXML
        private Label timeLbl;

        @FXML
        private Label trainsLbl;

        @FXML
        private Button xBtn;

        @FXML
        void handleID(ActionEvent event) {

        }

        @FXML
        void handleStatus(ActionEvent event) {

        }

        @FXML
        void handleX(ActionEvent event) {

        }

        @FXML
        void handleaboutme(ActionEvent event) {

        }

        @FXML
        void handleaddtrain(ActionEvent event) {

        }

        @FXML
        void handleenterID(ActionEvent event) {

        }

        @FXML
        void handlelinemonitor(MouseEvent event) {

        }

        @FXML
        void handleload(ActionEvent event) {

        String filename = fileName.getText();
        try {
            Line line = new Line(filename);
            //time=0;
            Simulation simulation = new Simulation(line);
            journeyTxtarea.setText(line.toString());
            linemonitorTA.setText(simulation.toString());
            //timeLbl.setText(settime(time));
        } catch (IOException e) {  //deal w error!
            throw new RuntimeException(e);


        }


        }

        @FXML
        void handlemonitor(ActionEvent event) {

        }

        @FXML
        void handleremove(ActionEvent event) {

        }

        @FXML
        void handlereset(ActionEvent event) {

        }

        @FXML
        void handlesearch(ActionEvent event) {

        }

        @FXML
        void handletick(ActionEvent event) {

        }

    }






