
package com.iotmonitor;

import javafx.application.Application;
//import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.scene.Scene;
import javafx.scene.control.*;
//import javafx.scene.control.Label;
import javafx.scene.layout.*;
//import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.concurrent.ThreadLocalRandom;



public class MainApp extends Application {

    private TableView<SensorDevice> tableView;
    private ObservableList<SensorDevice> devices;

    @Override
    public void start(Stage stage) {

        System.out.println("Starting IoT Device Monitor");

        //SensorDevice sd = new SensorDevice("PICO-001", "Temperature Sensor");
        //System.out.println(sd);


        /******/
         BorderPane root = new BorderPane();

        // TOP: Toolbar
        Label title = new Label("IoT Device Monitor");
        Button refreshButton = new Button("Refresh");

        HBox topBar = new HBox(20, title, refreshButton);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: lightblue;");

        root.setTop(topBar);

        // LEFT: Navigation
        Button devicesButton = new Button("Devices");
        Button settingsButton = new Button("Settings");

        VBox leftMenu = new VBox(10, devicesButton,
                               settingsButton);
        leftMenu.setPadding(new Insets(10));
        leftMenu.setPrefWidth(130);

        root.setLeft(leftMenu);
        
        // CENTER: Main content
        Label deviceInfo = new Label("No device selected");

        // CENTER: TableView
        tableView = new TableView<>();

        TableColumn<SensorDevice, String> nameCol =
                new TableColumn<>("Device Name");

        nameCol.setCellValueFactory(
                data -> data.getValue().nameProperty());
        
        TableColumn<SensorDevice, Double> ipCol =
                new TableColumn<>("Temperature");

        ipCol.setCellValueFactory(
            data -> data.getValue().temperatureProperty().asObject()
        );

        TableColumn<SensorDevice, Boolean> statusCol =
                new TableColumn<>("Status");

        statusCol.setCellValueFactory(
        data -> data.getValue().connectedProperty());

        tableView.getColumns().addAll(
                nameCol, ipCol, statusCol);

        //tableView.setColumnResizePolicy(
        //        TableView.CONSTRAINED_RESIZE_POLICY);

        // Create device data
        devices = FXCollections.observableArrayList();

        
        devices.add(new SensorDevice(
                "PICO-001", "Sensor 1"));

        devices.add(new SensorDevice(
                "PICO-002", "Sensor 2"));

        devices.add(new SensorDevice(
                "PICO-003", "Sensor 3"));

        tableView.setItems(devices);

        root.setCenter(tableView);
        
         // Begin updating temperatures
        startTemperatureSimulation(devices, tableView);


        // RIGHT: Device details
        Button connectButton = new Button("Connect");
        Button disconnectButton = new Button("Disconnect");
        VBox rightMenu = new VBox(10, connectButton,
                               disconnectButton);
        rightMenu.setPadding(new Insets(10));
        rightMenu.setPrefWidth(130);
        //rightMenu.setAlignment(Pos.TOP_RIGHT);
        root.setRight(rightMenu);
        /***
        Label details = new Label("Device Details");

        VBox rightPane = new VBox(details);
        rightPane.setPadding(new Insets(10));
        rightPane.setPrefWidth(150);

        root.setRight(rightPane);
        ***/

        // BOTTOM: Status bar
        Label status = new Label("Status: Ready");

        HBox bottomBar = new HBox(status);
        bottomBar.setPadding(new Insets(10));
        bottomBar.setStyle("-fx-background-color: lightgray;");

        root.setBottom(bottomBar);

        // Button event handlers
        refreshButton.setOnAction(e -> {
            status.setText("Status: Refreshing devices...");
        });

        devicesButton.setOnAction(e -> {
            deviceInfo.setText("Device list selected");
            status.setText("Status: Devices");
        });

        settingsButton.setOnAction(e -> {
            SensorDevice selected =
                tableView.getSelectionModel().getSelectedItem();

            if (selected != null) {
                selected.setConnected(!selected.isConnected());

                status.setText(
                    "Status: " + selected.getDeviceId() +
                    (selected.isConnected() ? " connected" : " disconnected")
                );
            }
        });

        connectButton.setOnAction(e -> {
            SensorDevice selected = 
                tableView.getSelectionModel().getSelectedItem();

            if(selected != null) {
                if(selected.isConnected() == false) {
                    selected.setConnected(true);
                }
            }
        });

        disconnectButton.setOnAction(e -> {
            SensorDevice selected = 
                tableView.getSelectionModel().getSelectedItem();

            if(selected != null) {
                if(selected.isConnected() == true) {
                    selected.setConnected(false);
                }
            }
        });
        /******/

        //Scene scene = new Scene(root, 450, 300);
        Scene scene = new Scene(root, 700, 400);

        stage.setTitle("IoT Device Monitor");
        stage.setScene(scene);
        stage.show();
        
    }

    private Timeline temperatureTimeline;

private void startTemperatureSimulation(
        ObservableList<SensorDevice> devices,
        TableView<SensorDevice> deviceTable) {

    temperatureTimeline = new Timeline(
        new KeyFrame(Duration.seconds(2), event -> {

            for (SensorDevice device : devices) {

                if (device.isConnected()) {

                    // Generate temperature between 15 and 30 C
                    double temperature =
                        ThreadLocalRandom.current()
                            .nextDouble(15.0, 30.0);

                    device.setTemperature(temperature);

                    System.out.printf(
                        "Device: %s, Temperature: %.2f C%n",
                        device.getDeviceId(),
                        temperature
                    );
                }
            }

            // Refresh TableView to display new values
            deviceTable.refresh();
        })
    );

    // Repeat indefinitely
    temperatureTimeline.setCycleCount(
        Timeline.INDEFINITE
    );

    // Start the simulation
    temperatureTimeline.play();
}

   @Override
     public void stop() {

       if (temperatureTimeline != null) {
             temperatureTimeline.stop();
       }

       System.out.println("Temperature simulation stopped");
     }

    public static void main(String[] args) {
        launch(args);
    }

}
