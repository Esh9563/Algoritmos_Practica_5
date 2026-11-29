package com.example.practica_5.Cartas;

import com.example.practica_5.Estructuras.ListaCircularDoble;

import java.util.ArrayList;

public class AdministradorCartas
{
    private ListaCircularDoble<Carta> todas = new ListaCircularDoble<>();
    private ArrayList<ListaCircularDoble<Carta>> porNivel = new ArrayList<>();
    private ArrayList<ListaCircularDoble<Carta>> porAtributo = new ArrayList<>();
    private ListaCircularDoble<Carta> ataqueMenorAMayor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> ataqueMayorAMenor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> defensaMenorAMayor = new ListaCircularDoble<>();
    private ListaCircularDoble<Carta> defensaMayorAMenor = new ListaCircularDoble<>();

}
