package com.example.practica_5.Cartas;

public class Carta
{
    private int id;
    private String nombre;
    private String tipo;
    private String atributo;
    private int nivel;
    private int ataque;
    private int defensa;
    private String descripcion;
    private String urlImagen;
    private String urlImagenPequena;

    public Carta(int id, String nombre, String tipo, String atributo, int nivel,
                 int ataque, int defensa, String descripcion, String urlImagen, String urlImagenPequena) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.atributo = atributo;
        this.nivel = nivel;
        this.ataque = ataque;
        this.defensa = defensa;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
        this.urlImagenPequena = urlImagenPequena;
    }

    public int getId()
    {
        return id;
    }

    public String getNombre()
    {
        return nombre;
    }

    public String getTipo()
    {
        return tipo;
    }
    public String getAtributo()
    {
        return atributo;
    }
    public int getNivel()
    {
        return nivel;
    }
    public int getAtaque()
    {
        return ataque;
    }
    public int getDefensa()
    {
        return defensa;
    }
    public String getDescripcion()
    {
        return descripcion;
    }
    public String getUrlImagen()
    {
        return urlImagen;
    }
    public String getUrlImagenPequena()
    {
        return urlImagenPequena;
    }
}
