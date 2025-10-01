package no.ntnu.idatt2003.cardgame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class MainPage {
  private StackPane root = new StackPane();
  private static final String defaultButtonStyle = "-fx-background-color: hotpink; " +
      "-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-padding: 5 20; -fx-background-radius: 5; " +
      "-fx-min-width: 150; -fx-max-width: 150";

  public MainPage() {
    // Main section
    HBox cardSection = new HBox(50);
    cardSection.setPadding(new Insets(50));
    Rectangle cardBox = new Rectangle(600, 400);


    cardSection.getChildren().add(cardBox);

    // side section where buttons are displayed
    HBox buttonSection = new HBox(50);
    buttonSection.setPadding(new Insets(50,50,400,700));
    buttonSection.prefHeight(600);

    Button dealCards = new Button("Deal cards");
    Button checkHand = new Button("Check hand");
    dealCards.setStyle(defaultButtonStyle);
    checkHand.setStyle(defaultButtonStyle);

    VBox buttonGroup = new VBox(30);

    buttonGroup.setAlignment(Pos.CENTER);
    buttonSection.setAlignment(Pos.CENTER);

    buttonGroup.getChildren().addAll(dealCards, checkHand);
    buttonSection.getChildren().add(buttonGroup);

    HBox underSection = new HBox(50);
    underSection.setPadding(new Insets(500, 50,50,50));


    root.getChildren().addAll(buttonSection, cardSection, underSection);
  }
  public StackPane getRoot() {
    return root;
  }
}
//package no.ntnu.idatt1005.gr4.view;
//
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.geometry.Insets;
//import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.control.ListView;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.StackPane;
//import javafx.scene.layout.VBox;
//import no.ntnu.idatt1005.gr4.PageSwitchApp;
//
//public class HomePage {
//  private final StackPane homeContent = new StackPane();
//
//  public HomePage() {
//
//    // creates lists with test data for inventory & shopping list
//    ListView<String> shoppingList = new ListView<>();
//    ObservableList<String> itemsShopping = FXCollections.observableArrayList(
//        "Item 1", "Item 2", "Item 3", "Item 4", "Item 5",
//        "Item 6", "Item 7", "Item 8", "Item 9", "Item 10"
//    );
//    ListView<String> inventoryList = new ListView<>();
//    ObservableList<String> itemsInventory = FXCollections.observableArrayList(
//        "Item 1", "Item 2", "Item 3", "Item 4", "Item 5",
//        "Item 6", "Item 7", "Item 8", "Item 9"
//    );
//
//    // adds test data to shopping list and creates the boxes
//    shoppingList.setItems(itemsShopping);
//    shoppingList.setPrefWidth(300);
//    shoppingList.setPrefHeight(600);
//
//    // adds test data to inventory list and creates the boxes
//    inventoryList.setItems(itemsInventory);
//    inventoryList.setPrefWidth(300);
//    inventoryList.setPrefHeight(600);
//
//    // setts up layout
//    HBox hbox = new HBox(80);
//    hbox.setPadding(new Insets(40));
//
//    homeContent.getChildren().add(shoppingList);
//
//    // create heading
//    Label headingLabel = new Label("Your Overview");
//    headingLabel.setStyle("-fx-font-size: 40px;");
//
//    HBox headingBox = new HBox(0, headingLabel);
//    headingBox.setPadding(new Insets(30, 30, 40, 40));
//
//    // creates buttons
//    Button addItemsInventoryButton = new Button("Add Items +");
//    Button addItemsShoppingButton = new Button("Add Items +");
//    addItemsInventoryButton.setStyle(PageSwitchApp.getDefaultButtonStyle());
//    addItemsShoppingButton.setStyle(PageSwitchApp.getDefaultButtonStyle());
//
//    // creates labels
//    Label homeInventoryList = new Label("Inventory");
//    Label homeShoppingList = new Label("Shopping List");
//
//    // Set font size for the labels
//    homeInventoryList.setStyle("-fx-font-size: 24px;");
//    homeShoppingList.setStyle("-fx-font-size: 24px;");
//
//    // sets position for labels
//    homeInventoryList.setPadding(new Insets(60, 60, 2, 2));
//    homeShoppingList.setPadding(new Insets(60, 60, 2, 2));
//
//    // create the boxes
//    VBox inventorySection = new VBox(10, homeInventoryList, inventoryList, addItemsInventoryButton);
//    VBox shoppingSection = new VBox(10, homeShoppingList, shoppingList, addItemsShoppingButton);
//
//
//    hbox.getChildren().addAll(inventorySection, shoppingSection);
//    homeContent.getChildren().addAll(headingBox, hbox);
//
//  }
//
//  public StackPane getHomeContent() {
//    return homeContent;
//  }
//}
