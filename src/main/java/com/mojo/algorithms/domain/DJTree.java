package com.mojo.algorithms.domain;

import com.mojo.algorithms.id.Identifiable;
import java.util.Map;
import java.util.Set;
import org.jgrapht.Graph;

public record DJTree<V extends Identifiable, E>(
    V root, Graph<V, E> graph, Map<Integer, Set<V>> dominatorLevels) {}
