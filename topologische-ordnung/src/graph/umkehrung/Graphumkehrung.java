package graph.umkehrung;

import graph.Graph;
import java.util.HashSet;
import java.util.ArrayList;

public class Graphumkehrung {

    // Berechne die Umkehrung der Nachbarschaftsliste.
    //
    // D.i. eine Abbildung von Knoten bis seinen Eltern.
    //
    // z.B.           
    //               
    // 5: [3,4]
    //
    // Hat die Umkehrung
    //
    // 3: [5]
    // 4: [5]
    public static ArrayList<HashSet<Integer>> graphumkehrung(Graph g) {

        ArrayList<HashSet<Integer>> um = new ArrayList<HashSet<Integer>>();

        for (int i = 0; i < g.groesse(); i++) {
            um.add(new HashSet<Integer>());
        }
        
        for (int i = 0; i < g.groesse(); i++) {

            ArrayList<Integer> nachbarn = g.nachbar.get(i);

            for (int j = 0; j < nachbarn.size(); j++) {
                um.get(nachbarn.get(j)).add(i);
            }
        }

        return um;
    }
}
