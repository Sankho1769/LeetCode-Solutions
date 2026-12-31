# 1791. Find Center of Star Graph

- Difficulty: Easy
- Topics: Graph
- Language: Java

## Approach: Compare the First Two Edges

In a star graph, the center node is present in every edge. Therefore, the center must be one of the two endpoints in the first edge and must also appear in the second edge.

1. Compare the first endpoint of the first edge with both endpoints of the second edge.
2. If either matches, return the first endpoint of the first edge.
3. Otherwise, return the second endpoint of the first edge.

## Complexity Analysis

- Time Complexity: O(1)
- Space Complexity: O(1)

## Key Learning

For a valid star graph, checking any two edges is sufficient to identify the common center node.
