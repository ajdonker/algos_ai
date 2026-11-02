package it.unibo.algos_ai.core

// result type returned from search strategy.solve
enum SearchResult[+S, +A]:
  case Found(path: List[A], finalState: S, totalCost: Double)
  case Failure
