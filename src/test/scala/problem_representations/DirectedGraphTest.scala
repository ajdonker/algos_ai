package it.unibo.algos_ai
package problem_representations
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

// ai generated repr of romania graph from presentation to use for testing
object Romania:

  enum City:
    case Arad, Zerind, Oradea, Sibiu, Timisoara
    case Lugoj, Mehadia, Drobeta, Craiova
    case RimnicuVilcea, Fagaras, Pitesti
    case Bucharest, Giurgiu, Urziceni, Hirsova
    case Eforie, Vaslui, Iasi, Neamt

  enum Road:
    case AradZerind, AradSibiu, AradTimisoara
    case ZerindOradea, OradeaSibiu
    case SibiuFagaras, SibiuRimnicuVilcea
    case TimisoaraLugoj, LugojMehadia
    case MehadiaDrobeta, DrobetaCraiova
    case CraiovaRimnicuVilcea, CraiovaPitesti
    case RimnicuVilceaPitesti, FagarasBucharest
    case PitestiBucharest, BucharestGiurgiu
    case BucharestUrziceni, UrziceniHirsova
    case HirsovaEforie, UrziceniVaslui
    case VasluiIasi, IasiNeamt

  import City.*
  import Road.*

  private val roads =
    List(
      (Arad, Zerind, AradZerind, 75),
      (Arad, Sibiu, AradSibiu, 140),
      (Arad, Timisoara, AradTimisoara, 118),
      (Zerind, Oradea, ZerindOradea, 71),
      (Oradea, Sibiu, OradeaSibiu, 151),
      (Sibiu, Fagaras, SibiuFagaras, 99),
      (Sibiu, RimnicuVilcea, SibiuRimnicuVilcea, 80),
      (Timisoara, Lugoj, TimisoaraLugoj, 111),
      (Lugoj, Mehadia, LugojMehadia, 70),
      (Mehadia, Drobeta, MehadiaDrobeta, 75),
      (Drobeta, Craiova, DrobetaCraiova, 120),
      (Craiova, RimnicuVilcea, CraiovaRimnicuVilcea, 146),
      (Craiova, Pitesti, CraiovaPitesti, 138),
      (RimnicuVilcea, Pitesti, RimnicuVilceaPitesti, 97),
      (Fagaras, Bucharest, FagarasBucharest, 211),
      (Pitesti, Bucharest, PitestiBucharest, 101),
      (Bucharest, Giurgiu, BucharestGiurgiu, 90),
      (Bucharest, Urziceni, BucharestUrziceni, 85),
      (Urziceni, Hirsova, UrziceniHirsova, 98),
      (Hirsova, Eforie, HirsovaEforie, 86),
      (Urziceni, Vaslui, UrziceniVaslui, 142),
      (Vaslui, Iasi, VasluiIasi, 92),
      (Iasi, Neamt, IasiNeamt, 87)
    )

  val romaniaGraph = DirectedGraph[City, Road](
    roads.flatMap { case (from, to, road, cost) =>
      List(
        from -> Edge(road, to, cost),
        to -> Edge(road, from, cost)
      )
    }.groupMap(_._1)(_._2)
  )
class DirectedGraphTest extends AnyFunSuite with Matchers {
  
    import Romania.*;
    
    test("graph contains all 20 cities") {
      romaniaGraph.adjMap.size shouldBe 20
    }

    test("Arad has three successors") {
      romaniaGraph.successors(City.Arad).size shouldBe 3
    }

    test("Arad connects to Sibiu with distance 140") {
      romaniaGraph.cost(
        City.Arad,
        Road.AradSibiu,
        City.Sibiu
      ) shouldBe 140
    }

    test("roads are bidirectional") {
      romaniaGraph.cost(
        City.Sibiu,
        Road.AradSibiu,
        City.Arad
      ) shouldBe 140
    }
  test("every edge has a reverse edge of equal cost") {
    for
      (city, edges) <- romaniaGraph.adjMap
      edge <- edges
    do
      romaniaGraph.cost(edge.dest, edge.action, city) shouldBe edge.cost
  }
}
