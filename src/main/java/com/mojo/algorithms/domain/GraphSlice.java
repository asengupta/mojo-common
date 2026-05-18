package com.mojo.algorithms.domain;

import java.util.List;
import org.jgrapht.Graph;
import org.jgrapht.GraphPath;

public record GraphSlice<V, E>(
    List<GraphPath<V, E>> allPaths,
    List<V> topologicallyOrderedVertices,
    Graph<V, E> sourceGraph) {}
