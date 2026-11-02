package it.unibo.algos_ai.problem_representations

trait Graph[S, A]:
  def successors(state: S): Iterable[(A, S)]
  def cost(from: S, action: A, to: S): Double

