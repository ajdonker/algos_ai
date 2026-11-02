package it.unibo.algos_ai.core

trait SearchStrategy:
  def solve[S, A](problem: SearchProblem[S, A]): SearchResult[S, A]
