# 3894. Traffic Signal Color

**Difficulty:** Easy  
**Topics:** Array, Simulation, Conditional Logic

[Problem on LeetCode](https://leetcode.com/problems/traffic-signal-color/)

## Problem

Given the remaining time `timer`, return `Green` for 0, `Orange` for 30, `Red` for 31 through 90 inclusive, and `Invalid` otherwise.

## Examples

| Input | Output |
|---|---|
| 60 | `Red` |
| 5 | `Invalid` |

## Constraints

- 0 <= timer <= 1000

## Approach: State Propagation

Allocate a lookup array with 1001 entries. Set the states at indices 0, 1, 30, 31 and 91. Iterate from 1 through `timer`, copying the previous state whenever the current entry is null. Return the entry at `timer`.

## Dry Run

For `timer = 60`, indices 1–29 become Invalid, index 30 is Orange, and indices 31–60 become Red. Therefore the result is Red.

## Correctness

The initialized indices are exactly the starting points of the five constant-state intervals. By induction, each uninitialized entry receives the correct state from the preceding index, because no transition occurs there. Initialized entries already contain the correct state. Thus every processed entry, including `dp[timer]`, is correct.

## Complexity

- Time: O(timer + 1) propagation steps, plus fixed allocation of 1001 entries. Under the fixed input bound the entire operation is bounded by a constant.
- Auxiliary space: O(1), since the array always contains 1001 entries.

## Alternative: Direct Conditions

```java
class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) return "Green";
        if (timer == 30) return "Orange";
        if (timer > 30 && timer <= 90) return "Red";
        return "Invalid";
    }
}
```

This alternative uses O(1) time and O(1) space without allocating a lookup array. The submitted Solution.java preserves the original state propagation algorithm.
