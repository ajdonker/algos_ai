package it.unibo.algos_ai.core

trait SearchStrategy:
  def solve[S, A](problem: SearchProblem[S, A]): SearchResult[S, A]

  protected def root[S, A](problem: SearchProblem[S, A]): SearchNode[S, A] =
    SearchNode(problem.initialState, None, None, 0.0)

  protected def expand[S, A](
    node: SearchNode[S, A],
    problem: SearchProblem[S, A]
  ): Iterable[SearchNode[S, A]] =
    problem.successors(node.state).map { case (action, state) =>
      SearchNode(state, Some(node), Some(action), node.pathCost + problem.stepCost(node.state, action, state))
    }

  protected def pathToNode[S, A](node: SearchNode[S, A]): List[A] =
    node.parent match
      case Some(parentNode) => pathToNode(parentNode) ++ node.action.toList
      case None => List.empty
