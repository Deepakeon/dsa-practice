package dsa.demo.dataStructures;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Graph{

		List<List<Integer>> adjList = new ArrayList<>();

		public Graph(int vertices){
			for(int i=0; i<vertices; i++){
				adjList.add(new ArrayList<>());
			}
		}

		public void addEdge(int source, int destination){
			adjList.get(source).add(destination);
			adjList.get(destination).add(source);
		}

        public static void dfs(int start, Graph graph, List<Boolean> visited){
            visited.set(start, true);

            for(int neighbor : graph.adjList.get(start)){
                if(!visited.get(neighbor)){
                    dfs(neighbor, graph, visited);
                }
            }

        }

        public static boolean hasCycleUsingDfs(Graph graph){
            List<Boolean> visited = new ArrayList<>(Collections.nCopies(5, false));
            for(int i=0; i<visited.size(); i++){
                if(!visited.get(i)){
                    if(Graph.hasCycle(i, -1, visited, graph)){
                        return true;
                    }
                }
            }

            return false;
        }

        public static boolean hasCycle(int src, int parent, List<Boolean> visited, Graph graph){
            visited.set(src, true);

            for(int neighbor: graph.adjList.get(src)){
                if(!visited.get(neighbor)){
                    if(hasCycle(neighbor, src, visited, graph)){
                        return true;
                    }
                }else if(parent != neighbor){
                    return true;
                }
            }

            return false;
        }

        public static Graph buildGraph(){
            Graph graph = new Graph(5);
		
            graph.addEdge(0, 1);
            graph.addEdge(0, 2);
            graph.addEdge(0, 3);
            graph.addEdge(1, 2);
            graph.addEdge(3, 4);

            return graph;
        }
	}
