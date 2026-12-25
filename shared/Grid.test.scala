package shared

class GridTest extends munit.FunSuite:
  test("rotations"):
    assertEquals(Dir.Up.rotated90Cw, Dir.Right)
    assertEquals(Dir.Up.rotated90Ccw, Dir.Left)
    assertEquals(Dir.Left.opposite, Dir.Right)

  test("dir chars round trip"):
    Dir.values.foreach(dir => assertEquals(Dir.fromChar(dir.toChar), Some(dir)))
    assertEquals(Dir.fromChar('x'), None)

  test("moving"):
    assertEquals(Pos(1, 1).moved(Dir.Up), Pos(0, 1))
    assertEquals(Pos(1, 1).moved(Dir.Right), Pos(1, 2))
    assertEquals(Pos(1, 1).manhattanDistance(Pos(3, 0)), 3)

  test("at is bounds checked"):
    val grid = Vector("ab".toVector, "cd".toVector)
    assertEquals(grid.at(Pos(1, 0)), Some('c'))
    assertEquals(grid.at(Pos(-1, 0)), None)
    assertEquals(grid.at(Pos(0, 2)), None)
