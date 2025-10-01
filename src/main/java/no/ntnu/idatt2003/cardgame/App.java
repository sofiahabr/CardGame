package no.ntnu.idatt2003.cardgame;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {
  public void start(Stage primaryStage) {
    MainPage mainPage = new MainPage();
    StackPane root = mainPage.getRoot();

    // Create a scene
    Scene scene = new Scene(root, 1000, 800);
    primaryStage.setScene(scene);
    primaryStage.setTitle("Card Game");


    // Show the window
    primaryStage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
