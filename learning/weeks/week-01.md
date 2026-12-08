# Week 1 — Arrays, Single Responsibility, and HTTP

**Planned dates** 14–20 December 2026.

## DSA

Practice indexing, traversal, reading and updating elements, linear searching, and aggregation. For each problem, explain the input and output, dry-run an example, then state time and auxiliary space complexity. Consider applicable boundaries such as a single element, repeated values, all zeros, and empty input if the constraints permit it.

1. [LC 1480 — Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/)
2. [LC 1920 — Build Array from Permutation](https://leetcode.com/problems/build-array-from-permutation/)
3. [LC 1672 — Richest Customer Wealth](https://leetcode.com/problems/richest-customer-wealth/)
4. [LC 485 — Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/)
5. [LC 1295 — Find Numbers with Even Number of Digits](https://leetcode.com/problems/find-numbers-with-even-number-of-digits/)
6. [LC 121 — Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
7. [LC 66 — Plus One](https://leetcode.com/problems/plus-one/)

## LLD

Refresh classes, objects, encapsulation and class responsibilities. Use the Single Responsibility Principle to identify distinct reasons a class might change. Sketch a refactor for a generic ticket service that handles both ticket management and notifications. Decide where each responsibility belongs and consider what should happen when a notification fails.

## HLD

Trace a client request through a server to its response. Identify methods, paths, headers, bodies and response status codes. Sketch a basic ticket API for creating, retrieving and updating tickets. Explain what information each request needs in a stateless interaction and choose responses for invalid input or a missing ticket.

## Flexible allocation

Use about 6 hours for DSA, 3 hours for LLD, 3 hours for HLD and 30 minutes for recall. Mix subjects across sessions as time allows. Defer a problem if you need more time to explain or review an earlier one.

## Revision and self-assessment

Revisit a difficult example from memory the next day and again several days later. Explain where an array traversal can go out of bounds, why two reasons for change might justify separate classes, and how HTTP responses should differ for malformed input and a missing resource. Draw the request lifecycle without looking at your notes.

## Workplace application

Sketch a sanitized ticket endpoint. Trace one success and one notification failure, identify which changes affect ticket management and notifications, and propose how to measure failure rates and response latency.
