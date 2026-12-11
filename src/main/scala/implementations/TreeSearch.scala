package it.unibo.algos_ai
package implementations

import core.{SearchNode, SearchProblem, SearchResult, SearchStrategy}

class TreeSearch extends SearchStrategy:
  def solve[S, A](problem: SearchProblem[S, A]): SearchResult[S, A] =
    val frontier = scala.collection.mutable.Queue(root(problem))

    while frontier.nonEmpty do
      val node = frontier.dequeue()
      if problem.isTarget(node.state) then
        return SearchResult.Found(pathToNode(node), node.state, node.pathCost)
      frontier.enqueueAll(expand(node, problem))

    SearchResult.Failure
