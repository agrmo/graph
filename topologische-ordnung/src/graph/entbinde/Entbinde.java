package graph.entbinde;

import graph.Graph;
import java.util.ArrayList;

public class Entbinde {

    // Entbinde den Knoten vom Graph.
    // Gib einen neuen Graphen aus.
    //
    // Bleibe den Knoten im Graphen stehen.
    // Der Vorteil ist, daß jeder Index bleibt stehen.
    public static Graph entbinde(Graph g, int knoten) {

        Graph gneu = new Graph(new int[][] {}, 0);
        ArrayList<ArrayList<Integer>> nachbarneu = new ArrayList<ArrayList<Integer>>();

        // Entbinde den Knoten von jeder anderen Nachbarliste.
        for (int i = 0; i < g.nachbar.size(); i++) {

            if (i == knoten) {

                // Tue nichts, aber der Knoten bleibt im Graphen stehen.
                nachbarneu.add(new ArrayList<Integer>());
                
            } else {
                
                // Füge ein.
                nachbarneu.add(new ArrayList<Integer>());
                ArrayList<Integer> nachbaralt = g.nachbar.get(i);

                for (int j = 0; j < nachbaralt.size(); j++) {
                    int nachbar = nachbaralt.get(j);

                    if (nachbar == knoten) {
                        // Tue nichts.
                    } else {
                        // Füge ein.
                        nachbarneu.get(nachbarneu.size() - 1).add(nachbar);
                    }
                }
            }
        }
        
        gneu.nachbar = nachbarneu;
        return gneu;
    }
}
