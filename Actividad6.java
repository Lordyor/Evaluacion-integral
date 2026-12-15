package com.lideratec;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Actividad6 {
    static class Nodo{
        String zona;
        int minutos;
        List<Nodo> conexiones;

        Nodo(String zona, int minutos){
            this.zona = zona;
            this.minutos = minutos;
            this.conexiones = new ArrayList<>();
        }
    }

    public static void DFS(Nodo actual, Set<Nodo> visitados, int tiempoTotal){
        if (visitados.contains(actual)){
            return;
        }

        visitados.add(actual);

        tiempoTotal += actual.minutos;

        System.out.println("Zona: " + actual.zona);
        System.out.println("Tiempo acumulado: " + tiempoTotal + "minutos");

        for (Nodo vecino : actual.conexiones){
            DFS(vecino, visitados,  tiempoTotal);
        }
    }

    public static void main(String[] args){
        Nodo a = new Nodo("Entrada", 3);
        Nodo b = new Nodo("Salon 1", 5);
        Nodo c = new Nodo("Salon 2", 4);
        Nodo d = new Nodo("Salon 3", 6);
        Nodo e = new Nodo("Piscina", 8);
        Nodo f = new Nodo("Auditorio", 7);
        Nodo g = new Nodo("Pasillo principal", 2);

        // Conexiones biblioteca
        a.conexiones.add(b);

        //Conexiones Salon 1
        b.conexiones.add(a);
        b.conexiones.add(c);
        b.conexiones.add(d);
        b.conexiones.add(e);
        b.conexiones.add(g);

        //Conexiones Salon 2
        c.conexiones.add(b);
        c.conexiones.add(g);
        c.conexiones.add(f);

        //Conexiones Salon 3
        d.conexiones.add(b);
        d.conexiones.add(f);
        d.conexiones.add(g);

        //Conexiones Piscina
        e.conexiones.add(b);

        //Conexiones Auditorio
        f.conexiones.add(c);
        f.conexiones.add(d);
        f.conexiones.add(g);

        //Conexiones Pasillo principal
        g.conexiones.add(b);
        g.conexiones.add(c);
        g.conexiones.add(d);
        g.conexiones.add(f);

        System.out.println("Tiempo en cruzar cada zona: ");

        Set<Nodo> visitados = new HashSet<>();

        DFS(a, visitados, 0);
    }
}
