package com.example.practica_5.Estructuras;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

public class Musica
{
    private MediaPlayer reproductor;
    private boolean sonando = false;

    public Musica(String nombreArchivo)
    {
        File archivo = new File(nombreArchivo);

        if (archivo.exists())
        {
            try
            {
                Media media = new Media(archivo.toURI().toString());
                reproductor = new MediaPlayer(media);
                reproductor.setCycleCount(MediaPlayer.INDEFINITE);
                reproductor.setVolume(0.4);
            }
            catch (Exception e)
            {
                System.out.println("No se pudo cargar la música: " + e.getMessage());
                reproductor = null;
            }
        }
    }

    public void reproducir()
    {
        if (reproductor != null)
        {
            reproductor.play();
            sonando = true;
        }
    }

    public void detener()
    {
        if (reproductor != null)
        {
            reproductor.pause();
            sonando = false;
        }
    }

    public boolean estaDisponible()
    {
        return reproductor != null;
    }

    public boolean estaSonando()
    {
        return sonando;
    }
}
