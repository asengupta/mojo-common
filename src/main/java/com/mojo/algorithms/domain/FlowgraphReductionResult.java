package com.mojo.algorithms.domain;

import java.util.List;
import org.jgrapht.Graph;

public record FlowgraphReductionResult<V, E>(
    Graph<V, E> limitFlowGraph, List<String> evolutions, boolean isReducible) {}
