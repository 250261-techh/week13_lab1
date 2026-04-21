package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FlashCardApp extends Application {
    private ArrayList<String[]> cards = new ArrayList<>();
    private int currentIndex = 0;
    private boolean showingQuestion = true;
    private Label lblIndex = new Label();
    private Label lblContent = new Label();

    @Override
    public void start(Stage stage) {
        File file = new File("cards.txt");
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.contains("|")) {
                    cards.add(line.split("\\|"));
                }
            }
        } catch (FileNotFoundException e) {

        }

        if (cards.isEmpty()) {
            Label error = new Label("No cards found. Add cards to cards.txt and restart.");
            VBox errorLayout = new VBox(error);
            errorLayout.setAlignment(Pos.CENTER);
            stage.setScene(new Scene(errorLayout, 480, 300));
            stage.show();
            return;
        }

        lblContent.setFont(Font.font("Futura", FontWeight.BOLD, 20));
        lblContent.setWrapText(true);
        lblContent.setAlignment(Pos.CENTER);
        lblContent.setPrefSize(400, 150);

        Button btnFlip = new Button("Flip");
        Button btnNext = new Button("Next");
        Button btnPrev = new Button("Previous");

        btnFlip.setOnAction(e -> {
            showingQuestion = !showingQuestion;
            refreshCard();
        });

        btnNext.setOnAction(e -> {
            currentIndex = (currentIndex + 1) % cards.size();
            showingQuestion = true;
            refreshCard();
        });

        btnPrev.setOnAction(e -> {
            currentIndex = (currentIndex - 1 + cards.size()) % cards.size();
            showingQuestion = true;
            refreshCard();
        });

        refreshCard();

        HBox controls = new HBox(10, btnPrev, btnFlip, btnNext);
        controls.setAlignment(Pos.CENTER);

        VBox root = new VBox(16, lblIndex, lblContent, controls);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 480, 300));
        stage.setTitle("Flashcard Study Tool");
        stage.show();
    }

    private void refreshCard() {
        String[] currentCard = cards.get(currentIndex);
        lblIndex.setText("Card " + (currentIndex + 1) + " / " + cards.size());

        if (showingQuestion) {
            lblContent.setText(currentCard[0]);
            lblContent.setStyle("-fx-background-color: lightblue; -fx-padding: 15; -fx-background-radius: 10; -fx-text-alignment: center;");
        } else {
            lblContent.setText(currentCard[1]);
            lblContent.setStyle("-fx-background-color: lightgreen; -fx-padding: 15; -fx-background-radius: 10; -fx-text-alignment: center;");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}