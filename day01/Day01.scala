package day01

import shared.readLines

type Input = Vector[Int]

def run(): Unit =
    val input = parseFile("day01/input").map(line => line.toInt)
    println(s"Part one result: ${calculatePart1(input)}")
    println(s"Part two result: ${calculatePart2(input)}")

def parseFile(path: String): Vector[String] = readLines(path)

def sortedByCount(input: Input): Vector[(Int, Int)] =
    input.distinct
        .map(id => (id, input.count(x => x == id)))
        .sortBy((_, cnt) => cnt)

def calculatePart1(input: Input): Long =
    sortedByCount(input)
        .takeRight(3)
        .map((id, _) => id)
        .product

def calculatePart2(input: Input): Long =
    sortedByCount(input)
        .take(3)
        .map((id, _) => id)
        .product
