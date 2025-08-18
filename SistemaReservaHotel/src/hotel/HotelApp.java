package hotel;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HotelApp extends Application {

    private ObservableList<Quarto> quartos;

    @Override
    public void start(Stage primaryStage) {
        quartos = FXCollections.observableArrayList(
                new QuartoSimples(101),
                new QuartoDuplo(202),
                new Suite(303)
        );

        Label titulo = new Label("Sistema de Reservas de Hotel");
        titulo.setFont(new Font("Arial", 24));
        titulo.setTextFill(Color.DARKBLUE);

        ListView<Quarto> listView = new ListView<>(quartos);
        listView.setPrefHeight(150);

        Label diasLabel = new Label("Número de dias:");
        TextField diasInput = new TextField();
        diasInput.setPromptText("Ex: 3");

        Button calcularBtn = new Button("Calcular Preço");
        calcularBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        Label resultado = new Label("Selecione um quarto e digite os dias.");
        resultado.setFont(new Font("Arial", 16));
        resultado.setTextFill(Color.DARKRED);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        grid.add(titulo, 0, 0, 2, 1); 
        grid.add(new Label("Quartos disponíveis:"), 0, 1);
        grid.add(listView, 0, 2, 2, 1); 
        grid.add(diasLabel, 0, 3);
        grid.add(diasInput, 1, 3);
        grid.add(calcularBtn, 0, 4, 2, 1);
        grid.add(resultado, 0, 5, 2, 1);

        GridPane.setHalignment(calcularBtn, javafx.geometry.HPos.CENTER);

        calcularBtn.setOnAction(e -> {
            Quarto selecionado = listView.getSelectionModel().getSelectedItem();
            if (selecionado != null && !diasInput.getText().isEmpty()) {
                try {
                    int dias = Integer.parseInt(diasInput.getText());
                    double total = selecionado.calcularPreco(dias);
                    resultado.setText("Preço total: R$ " + total);
                    resultado.setTextFill(Color.DARKGREEN);
                } catch (NumberFormatException ex) {
                    resultado.setText("Digite um número válido de dias.");
                    resultado.setTextFill(Color.RED);
                }
            } else {
                resultado.setText("Selecione um quarto e informe os dias.");
                resultado.setTextFill(Color.RED);
            }
        });

        Scene scene = new Scene(grid, 500, 400, Color.LIGHTGRAY);

        primaryStage.setTitle("Sistema de Reservas de Hotel");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
