package it.unibo.algos_ai.core
import it.unibo.algos_ai.problem_representations.DirectedGraph
import it.unibo.algos_ai.problem_representations.Edge
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class CoreTest extends AnyFunSuite with Matchers {
  import it.unibo.algos_ai.problem_representations.Romania.*

  val problem = SearchProblem.fromGraph(romaniaGraph, City.Arad, _ == City.Bucharest)

  test("initial state is Arad") {
    problem.initialState shouldBe City.Arad
  }

  test("Arad has three successors") {
    problem.successors(City.Arad).size shouldBe 3
  }

  test("Bucharest is a goal") {
    problem.isTarget(City.Bucharest) shouldBe true
  }
  test("Arad is not a goal") {
    problem.isTarget(City.Arad) shouldBe false
  }

  test("step cost is delegated to graph") {
    problem.stepCost(
      City.Arad,
      Road.AradSibiu,
      City.Sibiu
    ) shouldBe 140
  }

}
