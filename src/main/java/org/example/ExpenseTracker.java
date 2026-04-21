package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.util.Scanner;

import static java.lang.Double.parseDouble;

public class ExpenseTracker extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        File file = new File("expenses.txt");
        TextArea summary = new TextArea("");
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(12);
        gridPane.setPadding(new Insets(20));
        Label category = new Label("Category (e.g. Food, Transport):");
        TextField category1 = new TextField();
        Label amount = new Label("Amount");
        TextField amount1=new TextField();
        Label note =new Label("Note (optional description)");
        TextField note1 = new TextField();
        gridPane.add(category,0,0);
        gridPane.add(category1,1,0);
        gridPane.add(amount,0,1);
        gridPane.add(amount1,1,1);
        gridPane.add(note,0,2);
        gridPane.add(note1,1,2);

        Label status = new Label();

        Button add = new Button("Add Expense");
        Button show = new Button("Show Summary");
        Button clear = new Button("Clear Fields");



        add.setOnMouseClicked(addevent ->{
            String a,b,c;
            a=category1.getText().trim();
            b=amount1.getText().trim();
            c=note1.getText().trim();
            if (!a.isEmpty() && !b.isEmpty()){
                try{
                    double Amount = parseDouble(b);
                }catch (Exception e){
                    status.setText("Given amount is not valid");
                }
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))){

                    writer.write(a + "|" + b+"|"+c);
                    writer.newLine();
                    status.setText("Saved!");
                } catch (IOException e) {
                    status.setText("There was a problem while saving");
                    throw new RuntimeException(e);
                }


            }
        });




        show.setOnMouseClicked(showe->{
            double total=0;

            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] details = line.split("\\|");
                    total=total+parseDouble(details[1]);
                    summary.appendText(details[0]+" --- "+details[1]+" "+details[2]+"\n");

                }
                summary.appendText("Total: "+total);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        });








        clear.setOnMouseClicked(e->{
            amount1.clear();
            category1.clear();
            note1.clear();
            status.setText("");
        });
        summary.setEditable(false);
        VBox vBox = new VBox(gridPane,add,show,clear,status,summary);
        vBox.setSpacing(12);
        vBox.setPadding(new Insets(20));
        StackPane root = new StackPane(vBox);
        stage.setTitle("Expense Tracker");
        stage.setScene(new Scene(root,460,420));
        stage.show();

    }
}