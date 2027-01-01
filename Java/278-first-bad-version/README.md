# 278. First Bad Version

- Difficulty: Easy
- Topics: Binary Search
- Language: Java

## Approach: Binary Search

Search the version range from `1` to `n`.

- If `isBadVersion(mid)` is `true`, the first bad version is at `mid` or earlier, so move the right boundary to `mid`.
- Otherwise, the first bad version must be after `mid`, so move the left boundary to `mid + 1`.
- When both boundaries meet, that version is the first bad version.

## Complexity Analysis

- Time Complexity: O(log n) API calls
- Space Complexity: O(1)

## Key Learning

For versions numbered from `1` to `n`, initialize the binary-search boundaries as `left = 1` and `right = n`. Using `while (left < right)` keeps the search range valid and avoids checking an out-of-range version `0`.
