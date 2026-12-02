package com.example.metrorrey;
import java.util.*;
import es.upm.aedlib.graph.*;
public class Grafo {

    private UndirectedGraph<Estacion, Double> grafo;
    private Map<String, List<Vertex<Estacion>>> nodos;

    public Grafo() {
        this.grafo = new UndirectedAdjacencyListGraph<Estacion, Double>();
        this.nodos = new HashMap<String, List<Vertex<Estacion>>>();
    }

    public UndirectedGraph<Estacion, Double> getG() {

        Double[] tiemposLinea1 = {3.00, 2.00, 3.00, 2.00, 1.00, 2.00, 2.00, 1.00, 3.00, 2.00, 1.00, 2.00, 2.00, 2.00, 2.00, 2.00, 3.00, 1.00};
        Double[] tiemposLinea2 = {2.00, 2.00, 3.00, 3.00, 2.00, 2.00, 2.00, 2.00, 2.00, 1.00, 1.00, 1.00};
        Double[] tiemposLinea3 = {2.00, 2.00, 1.00, 2.00, 2.00, 1.00, 2.00, 2.00};
        Set<String> L1 = new HashSet<String>();
        L1.add("L1");
        Set<String> L2 = new HashSet<String>();
        L2.add("L2");
        Set<String> L3 = new HashSet<String>();
        L3.add("L3");
        ArrayList<Estacion> estaciones = new ArrayList<Estacion>();
        ArrayList<Vertex<Estacion>> vertices = new ArrayList<Vertex<Estacion>>();
        estaciones.add(new Estacion("Talleres", -4.8388, 7.5372, false, L1));
        estaciones.add(new Estacion("San Bernabé", -4.4776, 6.9188, false, L1));
        estaciones.add(new Estacion("Unidad Modelo", -3.8104, 6.2080, false, L1));
        estaciones.add(new Estacion("Aztlán", -3.0600, 5.1268, false, L1));
        estaciones.add(new Estacion("Penitenciaría", -2.5597, 4.1380, false, L1));
        estaciones.add(new Estacion("Alfonso Reyes", -2.5597, 3.3350, false, L1));
        estaciones.add(new Estacion("Mitras", -2.5597, 2.1619, false, L1));
        estaciones.add(new Estacion("Simón Bolívar", -2.6427, 1.4511, false, L1));
        estaciones.add(new Estacion("Hospital", -2.7267, 0.6470, false, L1));
        estaciones.add(new Estacion("Edison", -1.6713, 0.0923, false, L1));
        estaciones.add(new Estacion("Central", -0.7539, 0.0923, false, L1));
        estaciones.add(new Estacion("Cuauhtémoc", 0.0000, 0.0000, true, L1));
        estaciones.add(new Estacion("Del Golfo", 1.0282, -0.1235, false, L1));
        estaciones.add(new Estacion("Félix U. Gómez", 2.0293, -0.2469, false, L1));
        estaciones.add(new Estacion("Parque Fundidora", 2.8912, -0.2781, false, L1));
        estaciones.add(new Estacion("Y Griega", 3.7541, -0.3092, false, L1));
        estaciones.add(new Estacion("Eloy Cavazos", 5.2827, -0.6796, false, L1));
        estaciones.add(new Estacion("Lerdo de Tejada", 6.4227, -0.7107, false, L1));
        estaciones.add(new Estacion("Exposición", 7.1455, -0.7419, false, L1));

        estaciones.add(new Estacion("Sendero", 2.4188, 9.1740, false, L2));
        estaciones.add(new Estacion("Santiago Tapia", 2.1404, 8.1541, false, L2));
        estaciones.add(new Estacion("San Nicolás", 1.8901, 7.3823, false, L2));
        estaciones.add(new Estacion("Anáhuac", 1.4455, 6.0235, false, L2));
        estaciones.add(new Estacion("Universidad", 0.8618, 4.2614, false, L2));
        estaciones.add(new Estacion("Niños Héroes", 0.5835, 3.4584, false, L2));
        estaciones.add(new Estacion("Regina", 0.2842, 2.4221, true, L2));
        estaciones.add(new Estacion("Gral. Anaya", 0.0070, 1.1697, true, L2));
        estaciones.add(new Estacion("Cuauhtémoc", 0.0000, 0.0000, true, L2));
        estaciones.add(new Estacion("Alameda", -0.1391, -1.0199, true, L2));
        estaciones.add(new Estacion("Fundadores", -0.1952, -1.5449, true, L2));
        estaciones.add(new Estacion("Padre Mier", 0.1501, -1.9163, true, L2));
        estaciones.add(new Estacion("Gral. I. Zaragoza", 0.6668, -2.0387, true, L2));

        estaciones.add(new Estacion("Gral. I. Zaragoza", 0.6668, -2.0387, true, L3));
        estaciones.add(new Estacion("Santa Lucía", 1.8410, -1.6361, false, L3));
        estaciones.add(new Estacion("Col. Obrera", 1.9361, -0.8631, false, L3));
        estaciones.add(new Estacion("Félix U. Gómez", 2.0293, -0.2469, false, L3));
        estaciones.add(new Estacion("Metalúrgicos", 2.0983, 0.4281, false, L3));
        estaciones.add(new Estacion("Col. Moderna", 2.4367, 1.5956, false, L3));
        estaciones.add(new Estacion("Ruiz Cortines", 2.8912, 1.9770, false, L3));
        estaciones.add(new Estacion("Los Ángeles", 3.5309, 2.4408, false, L3));
        estaciones.add(new Estacion("Hospital Metropolitano", 4.3378, 3.0892, false, L3));


        for (int i = 0; i < estaciones.size(); i++) {
            Vertex<Estacion> vertice = grafo.insertVertex(estaciones.get(i));
            vertices.add(vertice);
            String nombreEstacion = vertice.element().getNombre();
            if (nodos.containsKey(nombreEstacion)) {
                nodos.get(nombreEstacion).add(vertice);
            } else {
                List<Vertex<Estacion>> lista = new ArrayList<>();
                lista.add(vertice);
                nodos.put(nombreEstacion, lista);
            }
        }

        //añadir linea 1

        for (int i = 0; i < 18; i++) {
            Vertex<Estacion> origen = vertices.get(i);
            Vertex<Estacion> destino = vertices.get(i + 1);
            grafo.insertUndirectedEdge(origen, destino, tiemposLinea1[i]);
        }
        // anadir linea 2
        int j = 0;
        for (int i = 19; i < 31; i++) {

            Vertex<Estacion> origen = vertices.get(i);
            Vertex<Estacion> destino = vertices.get(i + 1);
            grafo.insertUndirectedEdge(origen, destino, tiemposLinea2[j++]);
        }

        //añadir linea 3
        j = 0;
        for (int i = 32; i < 40; i++) {
            Vertex<Estacion> origen = vertices.get(i);
            Vertex<Estacion> destino = vertices.get(i + 1);
            grafo.insertUndirectedEdge(origen, destino, tiemposLinea3[j++]);
        }
        //Transbordo Cuauhtemoc, utilizo los indices 11 y 27 ya que son las posiciones en el array de vertices de las Estaciones de Cuauhtemoc con la L1 y L2 respectivamente
        Vertex<Estacion> origen = vertices.get(11);
        Vertex<Estacion> destino = vertices.get(27);
        grafo.insertUndirectedEdge(origen, destino, 1.00);

        //Transbordo Felix U.Gómez, utilizo la misma lógica con los indices que en el anterior
        origen = vertices.get(13);
        destino = vertices.get(35);
        grafo.insertUndirectedEdge(origen, destino, 1.00);

        //Transbordo General I. Zaragoza, utilizo la misma lógica con los indices que en el anterior
        origen = vertices.get(31);
        destino = vertices.get(32);
        grafo.insertUndirectedEdge(origen, destino, 3.00);


        return grafo;
    }

    public Map<String, List<Vertex<Estacion>>> getNodos() {
        return nodos;

    }
}




