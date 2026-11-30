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
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GUI extends Application
{

    private AdministradorCartas administrador = new AdministradorCartas();
    private Musica musica = new Musica("Intro.mp3");

    private BorderPane raiz = new BorderPane();
    private VisorCartas visor = new VisorCartas();
    private VBox menu;

    private ComboBox<String> cajaNivel = new ComboBox<>();
    private ComboBox<String> cajaAtributo = new ComboBox<>();
    private CheckBox casillaAtaque = new CheckBox("De menor a mayor");
    private CheckBox casillaDefensa = new CheckBox("De menor a mayor");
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

        menu = crearMenu();
        visor.getBotonVolver().setOnAction(e -> raiz.setCenter(menu));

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

        raiz.setStyle("-fx-background-color: #14162d;");
        raiz.setCenter(menu);
        raiz.setBottom(cajaSonido);

        musica.reproducir();

        ventana.setTitle("Yu-Gi-Oh! Dueling Heroes Mega Pack");
        ventana.setScene(new Scene(raiz, 1000, 860));
        ventana.show();
    }

    private VBox crearMenu()
    {
        Label titulo = new Label("Dueling Heroes Mega Pack");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titulo.setTextFill(Color.web("#f5d76e"));

        cajaNivel.setPromptText("Escoge un nivel");
        for (int nivel = 1; nivel <= 12; nivel++)
        {
            cajaNivel.getItems().add("" + nivel);
        }

        cajaAtributo.setPromptText("Escoge un atributo");
        for (int i = 0; i < AdministradorCartas.atributos.length; i++)
        {
            cajaAtributo.getItems().add(AdministradorCartas.atributos[i]);
        }

        cajaNivel.setPrefWidth(180);
        cajaAtributo.setPrefWidth(180);
        casillaAtaque.setTextFill(Color.WHITE);
        casillaDefensa.setTextFill(Color.WHITE);

        Button botonTodas = crearBotonMenu("Mostrar todas las cartas");
        Button botonNivel = crearBotonMenu("Mostrar cartas por nivel");
        Button botonAtributo = crearBotonMenu("Mostrar cartas por atributos");
        Button botonAtaque = crearBotonMenu("Mostrar cartas por puntos de ataque");
        Button botonDefensa = crearBotonMenu("Mostrar cartas por puntos de defensas");

        botonTodas.setOnAction(e -> {
            visor.mostrarLista("Todas las cartas", administrador.getTodas(), VisorCartas.todas);
            raiz.setCenter(visor);
        });

        botonNivel.setOnAction(e -> {
            if (cajaNivel.getValue() == null)
            {
                new Alert(Alert.AlertType.INFORMATION, "Elige un nivel primero.").showAndWait();
                return;
            }

            int nivel = Integer.parseInt(cajaNivel.getValue());
            visor.mostrarLista("Nivel " + nivel, administrador.getPorNivel(nivel), VisorCartas.nivel);
            raiz.setCenter(visor);
        });

        botonAtributo.setOnAction(e -> {
            if (cajaAtributo.getValue() == null)
            {
                new Alert(Alert.AlertType.INFORMATION, "Elige un atributo primero.").showAndWait();
                return;
            }
            String atributo = cajaAtributo.getValue();
            visor.mostrarLista("Atributo " + atributo, administrador.getPorAtributo(atributo), VisorCartas.atributo);
            raiz.setCenter(visor);
        });

        botonAtaque.setOnAction(e -> {
            boolean menorAMayor = casillaAtaque.isSelected();
            visor.mostrarLista("Puntos de ataque", administrador.getPorAtaque(menorAMayor), VisorCartas.ataque);
            raiz.setCenter(visor);
        });

        botonDefensa.setOnAction(e -> {
            boolean menorAMayor = casillaDefensa.isSelected();
            visor.mostrarLista("Puntos de defensa", administrador.getPorDefensa(menorAMayor), VisorCartas.defensa);
            raiz.setCenter(visor);
        });

        GridPane cuadricula = new GridPane();
        cuadricula.setHgap(25);
        cuadricula.setVgap(25);
        cuadricula.setAlignment(Pos.CENTER);
        cuadricula.add(botonTodas, 0, 0);
        cuadricula.add(botonNivel, 0, 1);
        cuadricula.add(cajaNivel, 1, 1);
        cuadricula.add(botonAtributo, 0, 2);
        cuadricula.add(cajaAtributo, 1, 2);
        cuadricula.add(botonAtaque, 0, 3);
        cuadricula.add(casillaAtaque, 1, 3);
        cuadricula.add(botonDefensa, 0, 4);
        cuadricula.add(casillaDefensa, 1, 4);

        VBox caja = new VBox(30, titulo, cuadricula);
        caja.setAlignment(Pos.CENTER);
        return caja;
    }


    private Button crearBotonMenu(String texto)
    {
        Button boton = new Button(texto);
        boton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        boton.setPrefWidth(350);
        boton.setPrefHeight(52);
        return boton;
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
