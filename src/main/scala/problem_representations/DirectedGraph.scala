package it.unibo.algos_ai.problem_representations

case class Edge[S, A](action: A, dest: S, cost: Double)

case class DirectedGraph[S, A](adjMap: Map[S, List[Edge[S, A]]]) extends Graph[S, A]:
  def successors(state: S): Iterable[(A, S)] = adjMap.getOrElse(state, List()).map(edge => (edge.action, edge.dest))
  def cost(from: S, action: A, to: S): Double = {
    adjMap.getOrElse(from, Nil).find(edge => edge.action == action && edge.dest == to).map(_.cost).getOrElse(throw new IllegalArgumentException("No edge found"))
  }
