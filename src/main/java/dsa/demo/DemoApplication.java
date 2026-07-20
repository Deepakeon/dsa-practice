package dsa.demo;

import java.util.ArrayList;
import java.util.List;

import dsa.demo.dataStructures.Graph;

public class DemoApplication {

	

	public static void main(String[] args) {
		Graph graph = Graph.buildGraph();

		// Graph.dfs(0, graph, new ArrayList<>(List.of(false, false, false, false, false)));
		boolean hasCycle = Graph.hasCycleUsingDfs(graph);
		System.out.println(hasCycle);
	}

}
