# Approaches and complexity

Use the simplest representation that makes the algorithm's invariant clear.

## Complexity analysis

- State time complexity for the worst case.
- State auxiliary space separately from input storage.
- Distinguish recursion depth from heap allocations.
- Mention amortized complexity where relevant.

## Edge cases

Before implementation, check empty or single-element inputs, duplicates, negatives, overflow,
null references, large bounds, and platform-specific input constraints.

## Testing

Place JUnit 5 tests under `src/test/java` and mirror the solution package. Cover:

- Typical inputs
- Minimum and maximum valid bounds
- Empty and single-element inputs
- Duplicates and negative values
- Multiple solutions or no solution, where applicable

## Recommended topics

Arrays and strings, hash maps, linked lists, stacks and queues, trees, graphs, sorting,
searching, recursion, dynamic programming, complexity analysis, and edge cases.
