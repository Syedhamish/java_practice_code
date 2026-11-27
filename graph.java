import java.util.*;
public class graph {
    public class edge{
        int src;
        int dest;
        public edge(int s, int d){
            this.src=s;
            this.dest=d;
        }

    }
    public static void creategrapgh(ArrayList<edge>graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(1,2));
        graph[1].add(new edge(1,2));
        graph[1].add(new edge(1,3));
        graph[2].add(new edge(2,0));
        graph[2].add(new edge(1,2));
        graph[2].add(new edge(2,3));

    }
    public static void main(String[]args){
        int v=4;
        ArrayList<edge>graph[]=new ArrayList[v];
    }
}
