package com.example.demo;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.Scene;
import javafx.scene.control.Label;


public class AlertBox {
    public static void display(String title,String massage) {
        Stage alertBox = new Stage();

        alertBox.initModality(Modality.APPLICATION_MODAL);
        alertBox.setTitle(title);
        alertBox.setMinWidth(250);

        Label label = new Label();
        label.setText(massage);
        Button closeButton = new Button("Exit");
        Button cancleButton = new Button("Cancle");
        cancleButton.setOnAction(e ->alertBox.close());

        VBox layout = new VBox(10);
        layout.getChildren().addAll(label,closeButton,cancleButton);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout);
        alertBox.setScene(scene);
        alertBox.setResizable(false);
        alertBox.showAndWait();

    }
}
