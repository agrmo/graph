package graph.ordnung;

import graph.Graph;
import java.util.Arrays;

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

        int[] ordnung = Ordnung.ordnung(g);

        System.out.println(Arrays.toString(ordnung));
    }

    public static void main(String[] args) {
        beispieleins();
    }
}
