package it.unibo.algos_ai.implementations
import it.unibo.algos_ai.core.{SearchProblem, SearchResult}
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import org.scalatest.matchers.should.Matchers.shouldBe
import org.scalacheck.Gen

class TreeSearchTest extends AnyFunSuite {
 val problem: SearchProblem[String, String] = new SearchProblem[String, String]:
  def initialState = "S"

  def successors(state: String): Iterable[(String, String)] = state match
   case "S" => List("deep" -> "A", "direct" -> "G")
   case "A" => List("next" -> "B")
   case "B" => List("deepGoal" -> "G")
   case _ => Nil

  def isTarget(state: String): Boolean = state == "G"

  def stepCost(from: String, action: String, to: String) = 1.0

  test("finds the shallowest goal") { // fails on first impl.
   new TreeSearch().solve(problem) shouldBe
    SearchResult.Found(List("direct"), "G", 1.0)
  }

  test("finds a goal in generated finite trees") {
   def nodeCount(branching: Int, depth: Int): Int =
    (0 to depth).map(level => math.pow(branching, level).toInt).sum

   val treeGen = for
    depth <- Gen.choose(0, 5)
    branching <- Gen.choose(1, 3)
    goal <- Gen.choose(0, nodeCount(branching, depth) - 1)
   yield (depth, branching, goal)

   val generatedTrees = Gen.listOfN(100, treeGen).sample.getOrElse {
    fail("ScalaCheck failed to generate finite trees")
   }

   generatedTrees.foreach { case (depth, branching, goal) =>
    val count = nodeCount(branching, depth)
    val treeProblem = new SearchProblem[Int, Int]:
     override def initialState: Int = 0

     override def successors(state: Int): Iterable[(Int, Int)] =
      (1 to branching)
       .map(offset => state * branching + offset)
       .filter(_ < count)
       .map(child => child -> child)

     override def isTarget(state: Int): Boolean = state == goal

     override def stepCost(from: Int, action: Int, to: Int): Double = 1.0

    new TreeSearch().solve(treeProblem) match
     case SearchResult.Found(_, finalState, _) => finalState shouldBe goal
     case SearchResult.Failure => fail(s"TreeSearch missed reachable goal $goal")
   }
  }
}
