package com.example.metrorrey;
import es.upm.aedlib.Pair;
import es.upm.aedlib.graph.*;

import java.util.*;

public class AEstrella {
    private Grafo grafo=new Grafo();
    private UndirectedGraph<Estacion,Double> gra;

    public AEstrella(){
        gra=grafo.getG();
    }

    public List<String> aEstrella(String origen, String destino,boolean lluvia){
        List<Vertex<Estacion>> actuales=grafo.getNodos().get(origen);
        Vertex<Estacion> fin=grafo.getNodos().get(destino).get(0);
        List<Vertex<Estacion>> cerrada= new ArrayList<>();
        PriorityQueue<Pair<Vertex<Estacion>,Double>> abierta = new PriorityQueue<>(Comparator.comparingDouble(Pair::getRight));
        Map<Vertex<Estacion>,Double> g=new HashMap<>();
        Map<Vertex<Estacion>,Vertex<Estacion>> padre=new HashMap<>();
        for(Vertex<Estacion> actual:actuales){
            g.put(actual,0.0);
            abierta.add(new Pair<>(actual,0.0+h(actual,fin)));
        }
        while(!abierta.isEmpty()){
            Vertex<Estacion> actual=abierta.poll().getLeft();
            if(actual.element().getNombre().equals(destino)) return ruta(actual,padre,g);
            cerrada.add(actual);
            for(Edge<Double> e:gra.edges(actual)){
                Vertex<Estacion> vecino =gra.opposite(actual,e);
                if(cerrada.contains(vecino)) continue;
                double coste =e.element();
                boolean esTransbordo=actual.element().getNombre().equals(vecino.element().getNombre());
                if(lluvia&&!esTransbordo&&(!actual.element().isSubterranea()||!vecino.element().isSubterranea()))
                    coste*=2.00;
                double gNuevo=g.get(actual)+coste;
                double f=gNuevo+h(vecino,fin);
                if(!g.containsKey(vecino)||gNuevo<g.get(vecino)){
                    g.put(vecino,gNuevo);
                    padre.put(vecino,actual);
                    abierta.add(new Pair<>(vecino,f));
                }
            }
        }
        return List.of();
    }

    public double h(Vertex<Estacion> origen,Vertex<Estacion> destino){
            double x= origen.element().getX()-destino.element().getX();
            double y= origen.element().getY()-destino.element().getY();
            double res= x*x + y*y;
            return res/70.0;
    }

    public List<String> ruta(Vertex<Estacion> v,Map<Vertex<Estacion>,Vertex<Estacion>> padre,Map<Vertex<Estacion>,Double> g){
        List<String> ruta=new ArrayList<>();
        ruta.addFirst(String.valueOf(g.get(v)));
        while(v!=null){
            if(ruta.isEmpty()||!ruta.getFirst().equals(v.element().getNombre())){
                ruta.addFirst(v.element().getNombre());
            }
            v=padre.get(v);
        }

        return ruta;

    }

}
