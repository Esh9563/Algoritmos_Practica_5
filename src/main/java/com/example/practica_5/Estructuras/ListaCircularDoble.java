package com.example.practica_5.Estructuras;

public class ListaCircularDoble <T>
{
    private NodoDoble<T> inicio;
    private NodoDoble<T> fin;
    private NodoDoble<T> actual;
    private int tamano;
    private int posicion;

    public ListaCircularDoble()
    {
        inicio = null;
        fin = null;
    }

    // insertaInicio
    public void insertaInicio(T dato)
    {
        NodoDoble<T> n = new NodoDoble<>(dato);

        if (inicio == null)
        {
            inicio = fin = n;
            n.setSig(inicio);
            n.setAnt(inicio);
        }
        else
        {
            n.setSig(inicio);
            inicio.setAnt(n);
            inicio = n;
            fin.setSig(inicio);
            n.setAnt(fin);
        }
    }

    // insertaFinal
    public void insertaFinal(T dato)
    {
        NodoDoble<T> n = new NodoDoble<>(dato);

        if (inicio == null)
        {
            inicio = fin = n;
            n.setSig(inicio);
            n.setAnt(inicio);
        }
        else
        {
            n.setSig(inicio);
            inicio.setAnt(n);
            fin.setSig(n);
            n.setAnt(fin);
            fin = n;
        }
        tamano++;
    }

    // eliminaInicio
    public T eliminaInicio()
    {
        if (inicio == null)
        {
            System.out.println("Lista vacía");
            return null;
        }

        T dato = inicio.getDato();

        if (inicio == fin)
        {
            inicio = fin = null;
        }
        else
        {
            fin.setSig(inicio.getSig());
            inicio = inicio.getSig();
            inicio.setAnt(fin);
        }
        return dato;
    }

    // eliminaFinal
    public T eliminaFinal()
    {
        if (inicio == null)
        {
            System.out.println("Lista vacía");
            return null;
        }

        T dato = fin.getDato();

        if (inicio == fin)
        {                  // solo un nodo
            inicio = fin = null;
        }
        else
        {
            NodoDoble<T> r = fin.getAnt();
            r.setSig(inicio);
            inicio.setAnt(r);
            fin = r;
        }
        return dato;
    }

    public int getTamano()
    {
        return tamano;
    }

    public int getPosicion()
    {
        return posicion + 1;
    }

    public T getActual()
    {
        return actual.getDato();
    }

    public T getSiguiente()
    {
        return actual.getSig().getDato();
    }

    public T getAnterior()
    {
        return actual.getAnt().getDato();
    }

    public void avanzar()
    {
        actual = actual.getSig();
        posicion++;

        if (posicion == tamano)
        {
            posicion = 0;
        }
    }

    public void retroceder()
    {
        actual = actual.getAnt();
        posicion--;

        if (posicion < 0)
        {
            posicion = tamano - 1;
        }
    }

    public void reiniciar()
    {
        actual = inicio;
        posicion = 0;
    }
}
