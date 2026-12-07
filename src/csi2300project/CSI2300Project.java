/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package csi2300project;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CSI2300Project extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception
    {
        // Loads Dashboard
        Parent root = FXMLLoader.load(
            getClass().getResource("/SmartStudyPlanner/Dashboard.fxml"));

        Scene scene = new Scene(root);

        primaryStage.setTitle("Smart Study Planner");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
