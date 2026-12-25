type DayFunction = () => Unit

// Register each new day here.
val days: Map[String, DayFunction] = Map(
    "day01" -> day01.run,
)

@main def aoc(day: String): Unit =
    days.get(day) match
        case Some(run) => run()
        case None =>
            Console.err.println(s"Day not found `$day`")
            sys.exit(1)
