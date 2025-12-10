package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
    	EmploymentForm form = new EmploymentForm();
        Scene scene = new Scene(form.getUI(), 900, 700);
        scene.getStylesheets().add(
        	    getClass().getResource("app.css").toExternalForm()
        	);

        stage.setTitle("JavaFX Test");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
