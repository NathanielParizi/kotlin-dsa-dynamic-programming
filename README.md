# Dynamic programming in Kotlin

Reuse smaller solutions for House Robber, Coin Change, and Longest Common Subsequence. A single LCS row retains the current and previous prefix information.

## Big O complexity

House Robber takes O(n) time and O(1) space. Coin Change takes O((A+1)(d+1)) time and O(A+1) space. LCS takes O((m+1)(n+1)) time and O(min(m,n)+1) space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
12
```
