import graphs.AdjacencyListGraph;
import graphs.AdjacencyListWeightedGraph;
import graphs.AdjacencyMatrixGraph;

public class Main {
    public static void main(String[] args) {
        AdjacencyMatrixGraph mGraph = new AdjacencyMatrixGraph(5, false);
        mGraph.addEdge(0, 1);
        mGraph.addEdge(0, 4);
        mGraph.displayMatrix();
        System.out.println("hasEdge(0,1): " + mGraph.hasEdge(0, 1));
        mGraph.getNeighbors(0);
        mGraph.removeEdge(0, 1);
        mGraph.displayMatrix();

        System.out.println();

        AdjacencyListWeightedGraph wGraph = new AdjacencyListWeightedGraph(5, false);
        wGraph.addWeightedEdge(0, 1, 10);
        wGraph.addWeightedEdge(0, 4, 20);
        wGraph.display();
        System.out.println("hasEdge(0,1): " + wGraph.hasEdge(0, 1));
        wGraph.getNeighbors(0);
        System.out.println("Degree of 0: " + wGraph.getDegree(0));

        System.out.println();

        AdjacencyListGraph lGraph = new AdjacencyListGraph(5, false);
        lGraph.addEdge(0, 1);
        lGraph.addEdge(0, 2);
        lGraph.display();
        System.out.println("hasEdge(0,1): " + lGraph.hasEdge(0, 1));
        lGraph.getNeighbors(0);
        System.out.println("Degree of 0: " + lGraph.getDegree(0));
        lGraph.removeEdge(0, 1);
        lGraph.display();
    }
}