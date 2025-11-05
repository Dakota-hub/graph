import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        Graph<String> socialNetwork = new Graph<>();

        Vertex<String> petya = socialNetwork.createVertex("Петя");
        Vertex<String> olya = socialNetwork.createVertex("Оля");
        Vertex<String> dasha = socialNetwork.createVertex("Даша");
        Vertex<String> katya = socialNetwork.createVertex("Катя");

        socialNetwork.createEdge(petya, olya);
        socialNetwork.createEdge(olya, dasha);
        socialNetwork.createEdge(dasha, petya);
        socialNetwork.createEdge(dasha, katya);

        Vertex<String> pasha = socialNetwork.createVertex("Паша");
        Vertex<String> kostya = socialNetwork.createVertex("Костя");

        socialNetwork.createEdge(pasha, kostya);

        System.out.println(socialNetwork.isConnected(petya, olya));
        System.out.println(socialNetwork.isConnected(petya, katya));
        System.out.println(socialNetwork.isConnected(pasha, kostya));
        System.out.println(socialNetwork.isConnected(dasha, kostya));
    }
}
