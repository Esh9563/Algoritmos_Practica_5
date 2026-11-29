package com.example.practica_5.GUI;

import java.io.IOException;

import com.example.practica_5.Cartas.AdministradorCartas;
import javafx.application.Application;
import javafx.application.Platform;

import javafx.scene.control.Alert;

import javafx.stage.Stage;

public class GUI extends Application
{

    private AdministradorCartas administrador = new AdministradorCartas();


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

        ventana.setTitle("Yu-Gi-Oh! Dueling Heroes Mega Pack");
        ventana.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
