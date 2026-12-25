package day01

// Paste the puzzle's example into day01/sample_input, set the expected
// results, then remove `.ignore`.
class Day01Test extends munit.FunSuite:
    test("sample part 1"):
        assertEquals(calculatePart1(parseFile("day01/sample_input").map(line => line.toInt)), 186276L)

    test("sample part 2".ignore):
        assertEquals(calculatePart2(parseFile("day01/sample_input").map(line => line.toInt)), 0L)
