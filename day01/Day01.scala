package day01

import shared.readLines

type Input = Vector[String]

def run(): Unit =
    val input = parseFile("day01/input")
    println(s"Part one result: ${calculatePart1(input)}")
    println(s"Part two result: ${calculatePart2(input)}")

def parseFile(path: String): Input = readLines(path)

// TODO: solve me
def calculatePart1(input: Input): Long = 0

// TODO: solve me
def calculatePart2(input: Input): Long = 0
