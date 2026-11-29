package graph.umkehrung;

import druck.menge.Mengedrucker;
import java.util.ArrayList;
import graph.Graph;
import java.util.HashSet;

public class Main {
    
    static void beispieleins() {
        //
        //           4       3
        //            \     /
        //             1   2
        //              \ /
        //          12-6-0-5-11
        //              / \
        //             7   8
        //            /     \
        //           9      10
        //

        // Soll etwas sinnvolles geben.
        int[][] paare = {{0,1},{0,2},{0,5},{0,6},{0,7},{0,8},
                         {1,4},{2,3},{5,11},{8,10},{7,9},{6,12}};
	
        int groesse = 13;
        Graph g = new Graph(paare, groesse);

        ArrayList<HashSet<Integer>> umkehrung = Graphumkehrung.graphumkehrung(g);

        for (int i = 0; i < umkehrung.size(); i++) {
            System.out.print(i + ": ");
            System.out.println(Mengedrucker.drucke(umkehrung.get(i)));
        }
    }

    public static void main(String[] args) {
        beispieleins();
    }
}
