package it.unibo.algos_ai
package core

case class SearchNode[S, A] (
 state: S,
 parent: Option[SearchNode[S, A]],
 action: Option[A],
 pathCost: Double
)
