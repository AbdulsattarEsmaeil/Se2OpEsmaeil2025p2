package main;

import gui.Fahrradcontrol;
import gui.FahrradgeschaeftAnwendungssystem;
import javafx.application.Application;
import javafx.stage.Stage;
import sun.launcher.resources.launcher;

public class Main extends Application {

	public void start(Stage primaryStage) {
		new Fahrradcontrol(primaryStage);
	}

	public static void main(String[] args) {
		launch(args);

	}
}
