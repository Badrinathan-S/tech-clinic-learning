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

## Session notes

### 14 December 2026

- **Two Sum recall.** Look up the complement before inserting the current index. With `[3, 3]` and target `6`, this prevents pairing index 0 with itself. The map takes O(n) space and the scan takes O(n) time on average.
- **[LC 1920](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/LC1920BuildArrayFromPermutation.java).** Practiced indirect indexing with `nums[nums[i]]`. Built a new array in one pass, then tried an in-place version. Decoding too early lost values needed later. Moving decoding to a second pass fixed that issue. Both methods passed the three Java 21 examples.
- **Single Responsibility Principle.** Group behaviors that change for the same reason. Token creation and expiry belong together. Email wording changes independently. Applied the same reasoning to invoice calculations and PDF layout. Discussed how to report a saved ticket when its confirmation email fails.
- **Next session.** Trace `[1, 3, 0, 2]` and fix the in-place case where an encoded value equals the array length. Expect `[3, 2, 1, 0]`. Recall SRP from memory, sketch the ticket service refactor and try LC 1672.

### 15 December 2026

- **Recall and LC 1920.** Explained why Two Sum checks before inserting. Fixed the in-place boundary bug with modulo. All three demos and the extra case `[1, 3, 0, 2]` passed.
- **LC 1672 and LC 485.** Reset wealth for each customer, but keep a streak across iterations until a zero appears. Checking the streak instead of the input kept it at zero. After correction both exercises passed all five examples each. Both use constant extra space.
- **Single Responsibility Principle.** Sketched the ticket service verbally. It coordinates persistence, email formatting and delivery. A failed optional email leaves the saved ticket intact. Briefly explored queues, the transactional outbox and duplicate delivery.
- **Next session.** 16 Dec (90 min) — Recall modulo, row totals and streaks (10 min). Try LC 1295 (20 min). Implement the ticket service in Java using SRP and discuss email failure (30 min). Trace a ticket request from client to server and back over HTTP (25 min). Record takeaways and progress (5 min).
- **18 December recall.** Revisit Two Sum and independent reasons for change.

#### Evening HLD session

Tracked about 94 active minutes through 10:51 PM IST, excluding both breaks. The final recall had no timestamp.

- **Client and server roles.** The ticket service receives requests from the browser and acts as a client when calling an email service. Traced a login request and a separate dashboard request.
- **HTTP messages.** Mixed up `Content-Type` (format of this body) and `Accept` (preferred response formats). In HTTP/1.1, `201 Created` belongs on the status line alongside the version. `Location` is a header that can identify the new ticket.
- **Methods and retries.** Matched all six ticket operations to their methods. PUT replaces a representation and PATCH applies changes. Initially assumed POST always returns 201. A login can return 200. Repeating DELETE can return 204 then 404 while the ticket remains absent, so the intended effect is unchanged.
- **Failure scenarios explored briefly.** A queue can hold pending work. Replication copies stored changes. Acknowledging a write before the standby has it risks losing that write on failover. Queue acceptance alone cannot confirm email delivery.
- **Next recall.** From memory, sketch a ticket POST and its response, explain both format headers and choose a status for a retry. Continue with status codes, REST, statelessness and the ticket API exercise.

### 17 December 2026 — Morning

- **Array recall.** For LC 1920, modulo recovers the original value and integer division retrieves the new one. Reset wealth for each customer. Update the longest streak during traversal so a shorter final streak cannot replace it.
- **[LC 1295](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/LC1295FindNumbersWithEvenNumberOfDigits.java).** Solved with hints on the loop condition. All five Java 21 examples passed. Each positive input has at most six digits, so the scan takes O(n) time and O(1) extra space. Checking the quotient too early misses the last digit. If zero were allowed, a do-while loop would count it once. Using `>= 0` would never terminate.
- **HTTP recall.** Revisit `Content-Type`, `Accept` and `Location`. Explained why login can return 200 and why repeated DELETE requests can have different responses but the same intended effect.
- **Ticket design.** TicketService coordinates validation, storage, formatting and delivery. Keep the saved ticket if confirmation fails and tell the customer both outcomes. Constructor injection supplies a dependency. It does not imply a network call.
- **Evening plan.** Start with [TicketValidator](../../lld/src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketValidator.java). Finish the five classes and run the three scenarios in Main. The scaffold still has seven unfinished methods.

#### Codex assessment — Day 4

Preliminary overall rating of **6.5/10** based on the first few sessions. Reassess as independent work accumulates. This is an informal coaching estimate, separate from TechClinic assessments.

- **Strengths.** Proposed the digit-counting approach independently, asked about optimization and explained why an email failure should leave the ticket saved.
- **Practice priorities.** Trace loop conditions before coding, explain division and modulo precisely, and distinguish receiving an object from calling a service. Revisit HTTP headers from memory.
- **Next session.** Before writing the validator, predict its behavior for null, blank and valid titles. Explain which class owns that decision. At the next DSA recall, redo LC 1295 without notes and explain termination for a single digit and a number ending in zero. Record which steps needed hints.
