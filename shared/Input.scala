package shared

import scala.io.Source
import scala.util.Using

/** Reads a whole file, e.g. `readFile("day01/input")`. Paths are relative to the repo root. */
def readFile(path: String): String =
  Using.resource(Source.fromFile(path))(_.mkString)

def readLines(path: String): Vector[String] =
  readFile(path).linesIterator.toVector

def parse2dMap(path: String): Vector[Vector[Char]] =
  readLines(path).map(_.trim.toVector)
