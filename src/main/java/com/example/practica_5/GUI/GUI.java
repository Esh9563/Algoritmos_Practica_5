package com.example.practica_5.GUI;

import java.io.IOException;

import com.example.practica_5.Cartas.AdministradorCartas;
import com.example.practica_5.Estructuras.Musica;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GUI extends Application
{
    private AdministradorCartas administrador = new AdministradorCartas();
    private Musica musica = new Musica("Intro.mp3");

    private BorderPane raiz = new BorderPane();

    private Button botonSonido = new Button("🔊");

    @Override
    public void start(Stage ventana)
    {
        try
        {
            administrador.cargar("cards.csv");
        }
        catch (IOException e)
        {
            new Alert(Alert.AlertType.ERROR, "No se pudo leer cards.csv: " + e.getMessage()).showAndWait();
            Platform.exit();
            return;
        }

        botonSonido.setFont(Font.font(18));
        botonSonido.setDisable(!musica.estaDisponible());
        botonSonido.setOnAction(e -> {
            if (musica.estaSonando())
            {
                musica.detener();
                botonSonido.setText("🔇");
            }
            else
            {
                musica.reproducir();
                botonSonido.setText("🔊");
            }
        });

        HBox cajaSonido = new HBox(botonSonido);
        cajaSonido.setAlignment(Pos.CENTER_RIGHT);
        cajaSonido.setPadding(new Insets(10));

        raiz.setBottom(cajaSonido);

        musica.reproducir();

        ventana.setTitle("Yu-Gi-Oh! Dueling Heroes Mega Pack");
        ventana.setScene(new Scene(raiz, 1000, 860));
        ventana.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
