package com.example.practica_5.GUI;

import com.example.practica_5.Cartas.Carta;
import com.example.practica_5.Estructuras.ListaCircularDoble;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class VisorCartas extends BorderPane
{
    public static int todas = 0;
    public static int nivel = 1;
    public static int atributo = 2;
    public static int ataque = 3;
    public static int defensa = 4;

    private ListaCircularDoble<Carta>  lista;
    private int modo;

    private Label etiquetaTitulo = new Label();
    private ImageView imagenAnterior = new ImageView();
    private ImageView imagenActual = new ImageView();
    private ImageView imagenSiguiente = new ImageView();
    private Label etiquetaNombre = new Label();
    private Label etiquetaDetalle = new Label();
    private Label etiquetaContador = new Label();
    private Label etiquetaDescripcion = new Label();
    private Button botonAnterior = new Button("< Anterior");
    private Button botonSiguiente = new Button("Siguiente >");
    private Button botonVolver = new Button("Volver al menú");

    public VisorCartas()
    {
        setStyle("-fx-background-color: #14162d;");
        setPadding(new Insets(15));

        // Arriba: título
        etiquetaTitulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        etiquetaTitulo.setTextFill(Color.web("#f5d76e"));
        BorderPane.setAlignment(etiquetaTitulo, Pos.CENTER);
        setTop(etiquetaTitulo);

        // Centro: Carta anterior, carta actual, siguiente carta
        HBox cajaCartas = new HBox(30, imagenAnterior, imagenActual, imagenSiguiente);
        cajaCartas.setAlignment(Pos.CENTER);
        setCenter(cajaCartas);

        // Abajo: nombre, dato, contador y botones
        etiquetaNombre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        etiquetaNombre.setTextFill(Color.WHITE);
        etiquetaDetalle.setFont(Font.font("Arial", 18));
        etiquetaDetalle.setTextFill(Color.web("#f5d76e"));
        etiquetaDetalle.setTextAlignment(TextAlignment.CENTER);
        etiquetaContador.setFont(Font.font("Arial", 15));
        etiquetaContador.setTextFill(Color.web("#b9b6d8"));

        // Cuadro de la descripción
        etiquetaDescripcion.setFont(Font.font("Arial", 14));
        etiquetaDescripcion.setTextFill(Color.WHITE);
        etiquetaDescripcion.setWrapText(true);
        etiquetaDescripcion.setAlignment(Pos.TOP_LEFT);
        etiquetaDescripcion.setPadding(new Insets(10, 15, 10, 15));
        etiquetaDescripcion.setMinSize(900, 260);
        etiquetaDescripcion.setPrefSize(900, 260);
        etiquetaDescripcion.setMaxSize(900, 260);
        etiquetaDescripcion.setStyle("-fx-background-color: #1d1b3a; -fx-background-radius: 6; "
                + "-fx-border-color: #f5d76e; -fx-border-radius: 6;");

        HBox cajaBotones = new HBox(15, botonVolver, botonAnterior, botonSiguiente);
        cajaBotones.setAlignment(Pos.CENTER);

        VBox cajaInferior = new VBox(6, etiquetaNombre, etiquetaDetalle, etiquetaContador, etiquetaDescripcion, cajaBotones);
        cajaInferior.setAlignment(Pos.CENTER);
        setBottom(cajaInferior);

        botonAnterior.setOnAction(e -> {lista.retroceder(); actualizar();});

        botonSiguiente.setOnAction(e -> {lista.avanzar();actualizar();});
    }

    public Button getBotonVolver()
    {
        return botonVolver;
    }

    public void mostrarLista(String titulo, ListaCircularDoble lista, int modo)
    {
        this.lista = lista;
        this.modo = modo;
        lista.reiniciar();
        etiquetaTitulo.setText(titulo);
        actualizar();
    }

    private void mostrarImagen(ImageView vista, String url, double ancho)
    {
        vista.setImage(new Image(url, ancho, 0, true, true, true));
    }

    private String getDetalle(Carta c)
    {
        if (modo == nivel)
        {
            return "Nivel " + c.getNivel();
        }
        else if (modo == atributo)
        {
            return "Atributo " + c.getAtributo();
        }
        else if (modo == ataque)
        {
            return "ATK " + c.getAtaque();
        }
        else if (modo == defensa)
        {
            return "DEF " + c.getDefensa();
        }

        String texto = c.getTipo();
        if (!c.getAtributo().isEmpty())
        {
            texto = texto + "  |  Atributo: " + c.getAtributo() + "  |  Nivel: " + c.getNivel() + "  |  ATK: " + c.getAtaque();

            if (c.getDefensa() >= 0)
            {
                texto = texto + "  |  DEF: " + c.getDefensa();
            }
        }
        return texto;
    }

    private void actualizar()
    {
        Carta actual = lista.getActual();
        mostrarImagen(imagenAnterior, lista.getAnterior().getUrlImagenPequena(), 90);
        mostrarImagen(imagenActual, actual.getUrlImagen(), 220);
        mostrarImagen(imagenSiguiente, lista.getSiguiente().getUrlImagenPequena(), 90);

        etiquetaNombre.setText(actual.getNombre());
        etiquetaDetalle.setText(getDetalle(actual));
        etiquetaContador.setText("(" + lista.getPosicion() + "/" + lista.getTamano() + ")");

        etiquetaDescripcion.setText(actual.getDescripcion());
    }
}
