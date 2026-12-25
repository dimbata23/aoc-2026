# Advent of Code 2026

Solutions in Scala 3, compiled to a native binary with [Scala Native](https://scala-native.org).

## Setup

- [Scala](https://www.scala-lang.org/download/) 3.5+ (the `scala` command is Scala CLI)
- [clang/LLVM](https://scala-native.org/en/stable/user/setup.html), which Scala Native uses to compile and link

## Usage

Run everything from the repo root.

```bash
scala run . -- day01                  # run a day (native)
scala test . --platform jvm           # quick test run on the JVM
scala test .                          # test the native build
scala setup-ide .                     # generate editor config (Metals / IntelliJ)
```

Optimized binary:

```bash
scala package --power . --native-mode release-fast -o aoc -f
./aoc day01
```

## Adding a day

1. Copy `day01` to `dayNN`, rename the files, and replace `day01`/`Day01` inside them.
2. Register it in `src/Main.scala`: `"dayNN" -> dayNN.run,`
3. Put your puzzle input in `dayNN/input` and the example in `dayNN/sample_input` (both are gitignored).
