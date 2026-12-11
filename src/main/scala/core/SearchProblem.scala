package it.unibo.algos_ai.core
import it.unibo.algos_ai.problem_representations.Graph

trait SearchProblem[S, A]:
  def initialState: S

  def successors(state: S): Iterable[(A, S)] // aka expand(node, problem) 

  def isTarget(state: S): Boolean

  def stepCost(from: S, action: A, to: S): Double

  // some .solve function like an apply on the problem that accepts as param or context param non-informed algo ex bfs
  // all algos have common interface impl that method - OO way

object SearchProblem:
  def fromGraph[S, A](graph: Graph[S, A], initial: S, goal: S => Boolean): SearchProblem[S, A] =
    new SearchProblem[S, A]:
      override def initialState: S = initial
      override def successors(state: S): Iterable[(A, S)] = graph.successors(state)
      override def isTarget(state: S): Boolean = goal(state)
      override def stepCost(from: S, action: A, to: S): Double = graph.cost(from, action, to)