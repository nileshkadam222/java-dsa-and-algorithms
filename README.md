# Java DSA and Algorithms

Java implementations of data structures and algorithms, with coding-platform submissions kept separate.

## Contents

- **Data structures:** arrays, strings, hash maps, linked lists, stacks, queues, trees, graphs, heaps, and trie
- **Algorithms:** sorting, searching, recursion, dynamic programming, greedy, backtracking, and math
- **Platform solutions:** LeetCode, HackerRank, GeeksforGeeks, and other submissions
- **Java examples:** collections, streams, file I/O, concurrency, and language demonstrations

## Project layout

```text
src/main/java/com/coding/problems/
  datastructures/
    arrays/
    strings/
    hashmaps/
    linkedlists/
    stacks/
    queues/
    trees/
    graphs/
    heaps/
    trie/
  algorithms/
    sorting/
    searching/
    recursion/
    dynamicprogramming/
    greedy/
    backtracking/
    math/
  platform/
    leetcode/
    hackerrank/
    gfg/
    other/
  java/
    collections/
    streams/
    concurrency/
src/main/resources/
src/test/java/com/coding/problems/
docs/
pom.xml
```

Package names describe the topic or concept. Platform-specific folders contain source from
HackerRank or GeeksforGeeks and should be used for provenance, not as the primary browsing structure.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer

## Build and test

```powershell
mvn test
mvn clean test
```

## Solution format

New solutions should include:

1. A concise problem statement or source link.
2. The chosen approach and key invariant.
3. Time and auxiliary-space complexity.
4. Edge-case handling.
5. Unit tests with normal, boundary, and invalid inputs.

See [`docs/approaches.md`](docs/approaches.md) for the complexity and testing guide.
