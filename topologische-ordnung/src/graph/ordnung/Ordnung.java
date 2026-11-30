package graph.ordnung;

import druck.menge.Mengedrucker;
import liste.Liste;
import graph.Graph;
import java.util.HashSet;
import graph.entbinde.Entbinde;
import java.util.Arrays;
import java.util.HashSet;
import suche.tiefe.elter.Tiefensucheelter;
import java.util.ArrayList;
import graph.umkehrung.Graphumkehrung;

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

            System.out.println("umk ");
            for (int i = 0; i < umkehrung.size(); i++) {
                System.out.println(Mengedrucker.drucke(umkehrung.get(i)));
            }

            // Finde einen Knoten der kein Elter besitzt.
            int suchindex = 0;
            boolean gefunden = false;
            
            while (!gefunden && suchindex < ord.length) {
                System.out.println("s " + suchindex);
                HashSet<Integer> eltern = umkehrung.get(suchindex);

                if (eltern.size() == 0 && !geloescht[suchindex]) {
                    System.out.println("gf " + suchindex);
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
                
            System.out.println(Arrays.toString(ord));
            index += 1;
        }

        return ord;
    }
}
