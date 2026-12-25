package shared

enum Dir(val toChar: Char):
  case Up extends Dir('^')
  case Right extends Dir('>')
  case Down extends Dir('v')
  case Left extends Dir('<')

  // Cases are declared in clockwise order, so rotating is just stepping through them.
  def rotated90Cw: Dir = Dir.fromOrdinal((ordinal + 1) % 4)
  def opposite: Dir = Dir.fromOrdinal((ordinal + 2) % 4)
  def rotated90Ccw: Dir = Dir.fromOrdinal((ordinal + 3) % 4)

object Dir:
  def fromChar(c: Char): Option[Dir] = values.find(_.toChar == c)

case class Pos(row: Int, col: Int):
  def +(other: Pos): Pos = Pos(row + other.row, col + other.col)
  def -(other: Pos): Pos = Pos(row - other.row, col - other.col)

  def moved(dir: Dir): Pos = dir match
    case Dir.Up    => copy(row = row - 1)
    case Dir.Down  => copy(row = row + 1)
    case Dir.Left  => copy(col = col - 1)
    case Dir.Right => copy(col = col + 1)

  def neighbours: Vector[Pos] = Dir.values.toVector.map(moved)

  def manhattanDistance(other: Pos): Int =
    (row - other.row).abs + (col - other.col).abs

extension [T](grid: Vector[Vector[T]])
  /** The value at `pos`, or None when it is out of bounds. */
  def at(pos: Pos): Option[T] = grid.lift(pos.row).flatMap(_.lift(pos.col))
