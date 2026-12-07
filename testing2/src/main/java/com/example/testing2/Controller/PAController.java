package com.example.testing2.Controller;


import com.example.testing2.Model.*;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

//import javax.swing.text.html.ImageView;
import java.awt.*;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PAController {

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
    private TextArea showtrainsTF;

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
    private ImageView logoImage;

    private static Simulation simulation;
    private static int time;
    private ArrayList<String> ids;
    private FilteredList<String> filtered;
    private ArrayList<String> filterednew = new ArrayList<>();
    private ArrayList<String> filterednew2;
    private StringBuilder sb2;


        @FXML
        public void initialize() {
//            try {
//                Image logo = new Image(getClass().getResourceAsStream("/com/example/pa2/Train.png"));
//                logoImage.setImage(logo);
//            } catch (NullPointerException e) {
//                System.err.println("Error loading Train.png: " + e.getMessage());
//            }

            monitorBtn.setDisable(true);
            journeyTxtarea.setDisable(true);
            resetBtn.setDisable(true);
            searchTF.setDisable(true);
            showtrainsTF.setDisable(true);
            removeBtn.setDisable(true);
            IDBtn.setDisable(true);
            statusBtn.setDisable(true);
            xBtn.setDisable(true);
            enterIDTF.setDisable(true);
            addtrainBtn.setDisable(true);
            linemonitorTA.setDisable(true);
            tickBtn.setDisable(true);
//              resetButton.setDisable(true);
//            searchField.setDisable(true);
//            trainListView.setDisable(true);
//            monitorButton.disableProperty().bind(Bindings.size(trainListView.getSelectionModel().getSelectedIndices()).isNotEqualTo(1));
//            removeButton.disableProperty().bind(Bindings.size(trainListView.getSelectionModel().getSelectedIndices()).isNotEqualTo(1));
//            stopMonitoringButton.setDisable(true);
//            addTrainField.setDisable(true);
//            addTrainButton.setDisable(true);
//            lineMonitorListView.setDisable(true);
//            tickButton.setDisable(true);
//            monitoredTrainLabel.setText("");
//            timerLabel.setText("Time: 0 min");
//
//            searchField.textProperty().addListener((observable, oldValue, newValue) -> {
//                filterTrains(newValue);
//            });
        }

    @FXML
    void handleID(ActionEvent event) {

    }

    @FXML
    void handleStatus(ActionEvent event) {

    }


    @FXML
    void handleaboutmeold(ActionEvent event) {
        try{
            Stage stage = new Stage();
//            Parent root = FXMLLoader.load(Paths.get("src/main/resources/aboutme.fxml"));
            Parent root = FXMLLoader.load(Paths.get("src/main/resources/aboutme.fxml").toUri().toURL());
            stage.setScene(new Scene(root));
            stage.setTitle("About the Programmer");
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(aboutmeLink.getScene().getWindow());
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleaboutme(ActionEvent event){
        try{
            Stage nstage = new Stage();
            Parent root = FXMLLoader.load(Paths.get("src/main/resources/aboutme.fxml").toUri().toURL());
            nstage.setScene(new Scene(root));
            nstage.setTitle("About the Programmer");
            nstage.initModality(Modality.WINDOW_MODAL);
            nstage.initOwner(aboutmeLink.getScene().getWindow());
            nstage.showAndWait();} catch (Exception e) {e.printStackTrace();}
    }

    @FXML
    void handleaddtrain(ActionEvent event) {
        String id = enterIDTF.getText();
        if (id.length() == 4) {

            if (simulation.getTrains().length>=1){
                for (Train t : simulation.getTrains()) {
                    if (t.getStationIndex() != 0) {
                        Train train = new Train(id, simulation.getLine());
                        simulation.addTrain(train);
                        //ArrayList ids = new ArrayList<String>();
                        //  ids.add(id);
                        showtrainsTF.appendText(id+"\n");
                        enterIDTF.clear();
                        linemonitorTA.setText(simulation.toString());

                    }
                    else{
                        alerts("tick");
                        break;
                    }
                }
            }else{ //no trains
                    Train train = new Train(id, simulation.getLine());
                    simulation.addTrain(train);
                    //ArrayList ids = new ArrayList<String>();
                    //  ids.add(id);
                    showtrainsTF.appendText(id+"\n");
                    enterIDTF.clear();
                    linemonitorTA.setText(simulation.toString());
            }

        } else {
            //deal w error!
            alerts("train name");
        }

    }

    @FXML
    void handleenterID(ActionEvent event) {

    }

    @FXML
    void handlefileName(ActionEvent event) {

    }

    @FXML
    void handlelinemonitor(MouseEvent event) {

    }

    @FXML
    void handleload(ActionEvent event) {
        String filename = fileName.getText();
        try {
            Line line = new Line(filename);
            time=0;
            simulation = new Simulation(line);
            journeyTxtarea.setText(line.toString());
            linemonitorTA.setText(simulation.toString());
            timeLbl.setText(settime(time));
            monitorBtn.setDisable(false);
            journeyTxtarea.setDisable(false);
            resetBtn.setDisable(false);
            searchTF.setDisable(false);
            showtrainsTF.setDisable(false);
            removeBtn.setDisable(false);
            IDBtn.setDisable(false);
            statusBtn.setDisable(false);
            xBtn.setDisable(false);
            enterIDTF.setDisable(false);
            addtrainBtn.setDisable(false);
            linemonitorTA.setDisable(false);
            tickBtn.setDisable(false);
        } catch (IOException e) {  //deal w error!
            alerts("file prob");
        }

    }

    private String settime(int time){
        return "Time: "+time+" min";
    }




        //filter as u type
        //click on monitor or remove
//        for (Train t : simulation.getTrains()) {
//            ids.add(t.getTrainID());
//        }
//        filtered = new FilteredList<>(ids, p -> true);
//        update();
//        showtrainsTF.textProperty().addListener((observable, oldValue, newValue) -> {
//            filtered.setPredicate(item -> {
//                if (newValue == null || newValue.isEmpty()) {
//                    return true;
//                }
//                String lowerCaseFilter = newValue.toLowerCase();
//                return item.toLowerCase().contains(lowerCaseFilter);
//            });
//            update();
//        });
//        if (filtered.size()>1){
//            monitorBtn.setDisable(true);
//            removeBtn.setDisable(true);
//        }
//        else{
//            monitorBtn.setDisable(false);
//            removeBtn.setDisable(false);
//        }
        //restart
//        String typed = searchTF.getText();
//        Train[] current = simulation.getTrains();
//        if (current!=null){
//            ArrayList<Train> filtered = (ArrayList<Train>) Arrays.stream(current).filter(train -> train.getTrainID().toUpperCase().contains(typed.toUpperCase())).toList();
//            showtrainsTF.setText(filtered.toString());
//
//        }
        @FXML
        void handlesearchold(KeyEvent event) {
//        String initialtext = showtrainsTF.getText();
//        String searched = searchTF.getText();
//        ArrayList<String> result = new ArrayList<>();
//        String[] elements = initialtext.split("\n");//array of elements
//        statusBtn.setText(elements.toString());
//        for (String s: elements){
//            if(s.contains(searched)){
//                result.add(s);
//            }
//        }
//        StringBuilder sb = new StringBuilder();
//        for (String x: result){
//            sb.append(x).append("\n");
//        }
//        showtrainsTF.setText(String.valueOf(sb));
    }
    private void test(){
        //String[] currtrain_arr = showtrainsTF.getText().split("\n");
        //List<String> filterednew = Arrays.asList(currtrain_arr);

//        for (String s: currtrain_arr){
//            if(s.contains(searchTF.getText())){
//                filterednew.add(s);
//            }
//        }

        sb2 = new StringBuilder();

        for (Train t: simulation.getTrains()){
            sb2.append(t.getTrainID()).append("\n");
        }
        String[] sb2_arr = sb2.toString().split("\n");//array of elements

        StringBuilder sbfinal = new StringBuilder();

        if (searchTF.getText()==""){ //didnt search
            showtrainsTF.setText(String.valueOf(sb2));
            //showtrainsTF.setText("EMPTY");

        }
        else {
            filterednew2 = new ArrayList<>();
            for (String s: sb2_arr){
                if(s.contains(searchTF.getText())){
                    filterednew2.add(s);
                }
            }
            //statusBtn.setText(String.valueOf(filterednew2));

            for (String x: filterednew2){
                sbfinal.append(x).append("\n");
            }
            //statusBtn.setText(String.valueOf(sbfinal));

            showtrainsTF.setText(String.valueOf(sbfinal));

        }
    }
    @FXML
    void handlesearch(KeyEvent event) {
        //test();
        //statusBtn.setText("yay1");

    }
    @FXML
    void handletyping(KeyEvent event){
        test();
        //statusBtn.setText("yay1");
    }





       //for search
//
//    private void update() {
//        StringBuilder sb = new StringBuilder();
//        for (String item : filtered) {
//            sb.append(item).append("\n");
//        }
//        showtrainsTF.setText(sb.toString());
//    }


    @FXML
    void handlemonitor(ActionEvent event) {
        if (filterednew2.size()==1){
            monitorBtn.setDisable(false);
            //String id = showtrainsTF.getText();
            String id = filterednew2.getFirst();
            Train train = simulation.getTrain(id);
            //show id and status
            IDBtn.setText(id);
            statusBtn.setText(train.toString());
            //clear search box
            searchTF.clear();
        }
        else if (showtrainsTF.getText().equals("")){
                alerts("no match");
        }
        else{
            //more than 1 result
            //SHOW ALERT
            //monitorBtn.setDisable(true);
            alerts("search too many");
        }

    }

    @FXML
    void handleremove(ActionEvent event) {
        //remove from list and monitor
        //test
           //test2();
        //end test
        if (filterednew2.size()==1) {
            removeBtn.setDisable(false);
            String id = filterednew2.getFirst();
            Train train = simulation.getTrain(id);
            StringBuilder sb3 = new StringBuilder();
            filterednew2.remove(id);
            simulation.removeTrain(id);
            for (Train t: simulation.getTrains()){
                sb3.append(t.getTrainID()).append("\n");
            }
            showtrainsTF.setText(String.valueOf(sb3));
            linemonitorTA.setText(simulation.toString());
            searchTF.clear();

        }
        else{
            alerts("search too many");
        }
    }//remove

    @FXML
    void handleX(ActionEvent event) {
        //stop monitoring
//        if (filtered.size()==1){
//            IDBtn.clear();
//            statusBtn.clear();
//            xBtn.setDisable(true);
//        }
//        else{
//            xBtn.setDisable(true);
//        }
        IDBtn.clear();
        statusBtn.clear();
        xBtn.setDisable(true);
    }

    @FXML
    void handletick(ActionEvent event) {
        //sim tick, time increase
        simulation.tick();
        linemonitorTA.setText(simulation.toString());
        time+=1;
        timeLbl.setText(settime(time));
        if (time==0){
            timeLbl.setText(settime(1));
        }


        if (IDBtn.getText()!="" && statusBtn.getText()!=""){
            Train train = simulation.getTrain(IDBtn.getText());
            statusBtn.setText(train.toString());
        }

    }


    @FXML
    void handlereset(ActionEvent event) {
        //prompt confirmation
        //reset timing and remove trains
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Reset Confirmation");
        alert.setHeaderText("Are you sure you want to reset the simulation?");
        alert.setContentText("This will clear all trains and reset the time.");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                if (simulation != null) {
                    simulation = new Simulation(simulation.getLine());
                    showtrainsTF.clear();
                    for (Train t: simulation.getTrains()){
                        simulation.removeTrain(t.getTrainID());
                    }
                    linemonitorTA.setText(simulation.toString());
                    time=0;
                    timeLbl.setText("Time: 0 mins");
                    IDBtn.clear();
                    statusBtn.clear();
                    searchTF.clear();

//                    currentTrains.clear();
//                    updateLineMonitor();
//                    currentTime = 0;
//                    timerLabel.setText("Time: 0 min");
//                    currentlyMonitoredTrain = null;
//                    monitoredTrainLabel.setText("");
//                    stopMonitoringButton.setDisable(true);
                }
            }
        });



    }

    private static void alerts(String s){
        //reset
        //
        if (s.equals("file prob")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("File Error");
            alert.setHeaderText("There was a problem reading the file");
            alert.showAndWait();

        }
        if (s.equals("train name")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Train ID Error");
            alert.setHeaderText("Train ID must be exactly 4 characters.");
            alert.showAndWait();
        }
        if (s.equals("tick")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Add Train Error");
            alert.setHeaderText("You have already added a train. Add the next train later in the simulation!");
            alert.showAndWait();
        }
        if (s.equals("search too many")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Train ID Search Error");
            alert.setHeaderText("More than one ID matches the criteria. Please refine your search further.");
            alert.showAndWait();
        }
        if (s.equals("no match")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Train ID Search Error");
            alert.setHeaderText("No matches found.");
            alert.showAndWait();
        }
        if (s.equals("add double")){

        }

    }

}
