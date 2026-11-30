package graph.ordnung;

import graph.Graph;
import graph.umkehrung.Graphumkehrung;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

// Berechne eine topologische Ordnung des Graphen.
//
// Annahme: Es gibt keinen Zyklus im Graphen. Sonst gibt es keine
// mögliche topologische Ordnung.
public class Ordnung {

    // Entbinde den Knoten von der Umkehrung.
    static void entbinde(ArrayList<HashSet<Integer>> umkehrung, int knoten) { 

        for (int i = 0; i < umkehrung.size(); i++) {

            HashSet<Integer> eltern = umkehrung.get(i);
            
            if (eltern.contains(knoten)) {
                eltern.remove(knoten);
            }
        }
    }

    public static int[] ordnung(Graph g) {

        int[] ord = new int[g.groesse()];
        int index = 0;

        for (int i = 0; i < ord.length; i++) {
            ord[i] = -1;
        }

        boolean[] geloescht = new boolean[g.groesse()];

        ArrayList<HashSet<Integer>> umkehrung = Graphumkehrung.graphumkehrung(g);

        while (index < ord.length) {

            // Finde einen Knoten der kein Elter besitzt.
            int suchindex = 0;
            boolean gefunden = false;
            
            while (!gefunden && suchindex < ord.length) {
                HashSet<Integer> eltern = umkehrung.get(suchindex);

                if (eltern.size() == 0 && !geloescht[suchindex]) {
                    gefunden = true;
                } else {
                    suchindex += 1;
                }
            }

            if (!gefunden) {
                System.out.println("Problem");
            }

            // Der Knoten ist gefunden.
            // Lösche den Knoten vom Graphen und entbinde seine Knoten.

            Ordnung.entbinde(umkehrung, suchindex);
            geloescht[suchindex] = true;
            ord[index] = suchindex;
                
            index += 1;
        }

        return ord;
    }
}
