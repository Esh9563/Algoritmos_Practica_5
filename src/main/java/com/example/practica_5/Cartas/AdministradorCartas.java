package com.example.practica_5.Cartas;

import com.example.practica_5.Estructuras.ListaCircularDoble;

import java.util.ArrayList;

public class AdministradorCartas
{
    //Atributos como vienen en el archivo CSV
    public static String[] atributos = {"DARK", "LIGHT", "EARTH", "WATER", "FIRE", "WIND"};

    private ListaCircularDoble<Carta> todas = new ListaCircularDoble<>();
    private ArrayList<ListaCircularDoble<Carta>> porNivel = new ArrayList<>();
    private ArrayList<ListaCircularDoble<Carta>> porAtributo = new ArrayList<>();
    private ListaCircularDoble<Carta> ataqueMenorAMayor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> ataqueMayorAMenor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> defensaMenorAMayor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> defensaMayorAMenor = new ListaCircularDoble<>();


    public ListaCircularDoble<Carta> getTodas()
    {
        return todas;
    }

    public ListaCircularDoble<Carta> getPorNivel(int nivel)
    {
        return porNivel.get(nivel);
    }

    public ListaCircularDoble<Carta> getPorAtributo(String atributo)
    {
        for (int i = 0; i < atributos.length; i++)
        {
            if (atributos[i].equals(atributo))
            {
                return porAtributo.get(i);
            }
        }

        return null;
    }

    public ListaCircularDoble<Carta> getPorAtaque(boolean menorAMayor)
    {
        if (menorAMayor)
        {
            return ataqueMenorAMayor;
        }

        return ataqueMayorAMenor;
    }

    public ListaCircularDoble<Carta> getPorDefensa(boolean menorAMayor)
    {
        if (menorAMayor)
        {
            return defensaMenorAMayor;
        }

        return defensaMayorAMenor;
    }

    private void armarListas(ArrayList<Carta> cartas)
    {
        for (int i = 0; i < cartas.size(); i++)
        {
            Carta c = cartas.get(i);
            todas.insertaFinal(c);

            if (c.getNivel() >= 1 && c.getNivel() <= 12)
            {
                porNivel.get(c.getNivel()).insertaFinal(c);
            }

            if (!c.getAtributo().isEmpty())
            {
                ListaCircularDoble<Carta> lista = getPorAtributo(c.getAtributo());

                if (lista != null)
                {
                    lista.insertaFinal(c);
                }
            }
        }
    }
}
