# Week 1 — Arrays, Single Responsibility, and HTTP

**Planned dates** 14–20 December 2026.

**Completed 21 December 2026** after the evening session continued past midnight. [Week 1 assessment and recall plan](#week-1-assessment).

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
- **[LC 1920](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/LC1920BuildArrayFromPermutation.java).** Practiced indirect indexing with `nums[nums[i]]`. Built a new array in one pass, then tried an in-place version. Decoding too early lost values needed later. Moving decoding to a second pass fixed that issue. Both methods passed the three Java 21 examples.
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
- **[LC 1295](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/LC1295FindNumbersWithEvenNumberOfDigits.java).** Solved with hints on the loop condition. All five Java 21 examples passed. Each positive input has at most six digits, so the scan takes O(n) time and O(1) extra space. Checking the quotient too early misses the last digit. If zero were allowed, a do-while loop would count it once. Using `>= 0` would never terminate.
- **HTTP recall.** Revisit `Content-Type`, `Accept` and `Location`. Explained why login can return 200 and why repeated DELETE requests can have different responses but the same intended effect.
- **Ticket design.** TicketService coordinates validation, storage, formatting and delivery. Keep the saved ticket if confirmation fails and tell the customer both outcomes. Constructor injection supplies a dependency. It does not imply a network call.
- **Evening plan.** Start with [TicketValidator](../../lld/src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketValidator.java). Finish the five classes and run the three scenarios in Main. The scaffold still has seven unfinished methods.

#### Codex assessment — Day 4

Preliminary overall rating of **6.5/10** based on the first few sessions. Reassess as independent work accumulates. This is an informal coaching estimate, separate from TechClinic assessments.

- **Strengths.** Proposed the digit-counting approach independently, asked about optimization and explained why an email failure should leave the ticket saved.
- **Practice priorities.** Trace loop conditions before coding, explain division and modulo precisely, and distinguish receiving an object from calling a service. Revisit HTTP headers from memory.
- **Next session.** Before writing the validator, predict its behavior for null, blank and valid titles. Explain which class owns that decision. At the next DSA recall, redo LC 1295 without notes and explain termination for a single digit and a number ending in zero. Record which steps needed hints.

### 18 December 2026

- **Missed.** No study session. The 17 December evening plan (finish the SRP classes) carried over to 19 December.

### 19 December 2026 — Evening (continued past midnight)

- **Recall.** Remembered dividing by 10 and the condition `value > 0` for LC 1295. First said the loop should stop when `value >= 0`, then needed guidance to trace the counter and to see why do-while matters only for 0. Explained Two Sum's check-before-insert ordering with `[3, 3]` without hints. Gave a fresh SRP example (`CarEngine` and `CarDoor`) with one change scenario for each. Explained `Content-Type` and `Accept` correctly, but treated `Location` as the request path. After an explanation, answered `Location: /api/users/42` correctly.
- **[SRP ticket service](../../lld/src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketService.java).** Asked about null and blank titles before coding, then implemented all seven methods. All three `Main` scenarios passed with Java 21. Saving before sending keeps ticket 102 stored when the email fails. The first draft of the approach skipped the save step and the failure message, and the first run left the ticket ID out of the customer message. Argued that ID uniqueness belongs to whatever generates IDs, not the repository. `put` silently overwrites a duplicate key. Explained `||` short-circuiting the wrong way round at first: `title == null` is true, so `isBlank()` is skipped. Named the single class to change for four new requirements.
- **[LC 121](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/LC121BestTimeToBuyAndSellStock.java).** The first idea (buy at the overall minimum) failed on `[2, 4, 1]`, which you found yourself in a dry run. With guided questions, reached "if you sell today, buy at the lowest earlier price" and tracking the lowest price and best profit rather than the highest price. All six examples passed. O(n) time and O(1) space.
- **[Ticket API](../../hld/fundamentals/http-rest/ticket-api.md).** Chose the correct methods (POST, GET, PATCH). Learned plural collection paths and "path" versus the `Location` header. In the create response, put `GET api/tickets/101` where `Location` belongs and returned `{"message": "success"}` instead of the created ticket. Mixed up 400 and 422 (malformed versus invalid values) and returned 200 for a missing ticket instead of 404. A fresh check of three cases was then answered correctly. Statelessness: identity is sent on every request, as a token in the `Authorization` header, not credentials in the body. 401 versus 403 answered correctly without hints.
- **Environment.** The default `java` is 17. Demos ran with the installed Corretto 21. `mvnw` is missing from the repository even though setup and VS Code tasks expect it.
- **Revisit around 22 December.** Loop stop conditions, `Location` versus path, 400 versus 422 versus 404, and `||`/`&&` short-circuiting. Redo LC 121 without notes around 22–23 December.
- **Next session (20 December).** LC 66 (optional), draw the request lifecycle from memory, explain where an array traversal goes out of bounds, the workplace application, and the Week 1 recap.

### 20 December 2026 — Week 1 in progress

- **Tracker check.** Verified the 18–19 December log, LC 121, design exercises, five mistakes and four reviews due 22 December. Study minutes for 19 December remain blank because they were not recorded.
- **Progress.** Seven array problems are solved, including Two Sum. SRP and the ticket API exercise are complete. Arrays and HTTP/REST remain in progress.
- **Remaining work.** Recall LC 1920, LC 485 and LC 1672, then attempt LC 66 (Plus One). Explain array bounds, draw the HTTP request lifecycle from memory, and finish the workplace application and Week 1 recap.

#### Session update · Paused until 11 PM IST

- **DSA recall.** Independently explained bounds, empty arrays and LC 1672. LC 485 needed a prompt about a final streak. LC 1920 needed guidance on retaining the original as the remainder. Retry without notes on 21 December.
- **LC 66.** Fixed the loop direction. Carry handling still failed all five examples. The requested Codex solution passed all five in Java 21. Retry the carry stop on `[9,2,9]` independently.
- **[HTTP lifecycle](../../hld/fundamentals/http-rest/ticket-api.md).** Recalled DNS and TCP, then learned TLS identity checks, key agreement and symmetric encryption. Mixed up the collection and item in `Location`, then correctly identified `/api/orders/789`. Redraw the lifecycle without prompts.
- **[SRP](../../lld/notes/solid/srp.md).** Distinguished identity, permissions and input checks. After clarification, placed the monthly quota decision in the service before saving. Storage belongs to the repository.
- **Resume at 23:00 IST on 20 December.** Decide how to respond when a ticket saves but email fails. Cover customer impact, recovery and measurement, then complete the Week 1 assessment. Actual study minutes were not supplied.

#### 20–21 December 2026 — Session resumed and Week 1 completed

All three topics and both design exercises are complete. The seven solved problems include Two Sum. LC 66 remains attempted because Codex supplied the working solution. The assessment was verbal. No new coding attempts or study minutes were inferred.

##### Workplace application

If a ticket saves but email fails, confirm creation, show the ticket ID and tell the customer that confirmation failed. The customer can refer to the existing ticket without submitting another one.

- **Independent proposal.** Persist delivery state, poll pending records periodically and record a reason when the business retry policy ends further attempts.
- **With coaching.** A scheduled job can poll the database. A queue carries messages for a worker. Distinguish pending, sent and permanently failed deliveries. Duplicate delivery after a crash remains an optional later exercise.
- **Measurement.** Identified observability independently. Codex supplied the metrics. Compare the percentage of confirmations delivered within a fixed window, time to delivery and missing-email complaints per 1,000 tickets before and after retries. Track ticket creation latency separately. This was a design discussion. No production change or measured improvement was reported.

## Week 1 assessment

**Codex coaching score 8.3/10** on 20–21 December 2026. The seven ratings total 58/70, rounded to one decimal on a ten-point scale. The Day 4 estimate was 6.5/10. The exercises and assistance differed, so use the evidence below for future comparisons. Neither rating is a TechClinic assessment.

| Area | Score | Evidence and assistance |
|---|---:|---|
| Q1 · Array maximum | 9/10 | Started at zero. After an all-negative example, requested constraints and independently refined the answer to start at the first element and scan from index 1. Correct O(n) time and O(1) space. |
| Q2 · Two Sum | 9/10 | Independently explained lookup before insertion and traced two threes to distinct indices. Returned indices for a boolean question. Say “one pass over n elements” with average O(n) time and O(n) space. |
| Q3 · Stock profit | 8/10 | Recalled the running minimum and traced the best profit to 5. Initially subtracted the best profit. Corrected the expression to today's price minus the lowest earlier price after the mismatch was flagged. |
| Q4 · Single Responsibility | 9/10 | Separated calculation, storage, PDF generation and email. Clarified that InvoiceService holds references to its dependencies. Independently explained that a change in workflow order changes the coordinator. |
| Q5 · Client and server | 8/10 | Recalled DNS, TCP, TLS and a possible server path. Named certificate and hostname checks. Corrected handshake terminology with help. TCP provides ordered bytes. A load balancer, gateway and database are optional. |
| Q6–8 · HTTP and REST | 7/10 | See the three response checks below. |
| Workplace application | 8/10 | Proposed persistent state, polling and failure reasons. Needed teaching on which measurements show customer impact. |

### HTTP response checks

1. **Q6.** Independently chose POST, the collection path, JSON headers, request body and 201 Created. Recalled `Location` when asked. Substituted a notification message for the resource. Codex supplied `{"id":101,"title":"Unable to login"}`. Retry with a different resource and include the response content type.
2. **Q7.** Correctly chose 400 for malformed JSON, 404 for missing tickets, 401 for missing authentication and 403 for insufficient permission. Recalled this API's 422 convention for a blank title after a prompt.
3. **Q8.** Recognized PUT and DELETE and explained why repeated creation can duplicate tickets. Initially excluded GET because it makes zero changes. After teaching, explained why DELETE can return 204 then 404 while leaving the resource absent. Compare the intended effect of one request with repeated requests.

### Recall plan

| December 2026 | Retry without notes |
|---|---|
| 21 | Encode a fresh LC 1920 example. Trace LC 66 on 929 and 99 and explain when carry stops. |
| 22 | Draw HTTPS from DNS through the response. Explain SYN, SYN-ACK, ACK and TLS. Recreate a 201 response, classify 400 versus 422 and explain GET and DELETE. Trace digit counting and Java short-circuiting. |
| 23 | Redo stock profit, an all-negative maximum and a final streak of ones. |
| 27 | Revisit Two Sum, row totals and the ticket recovery design. Choose a customer metric and explain how to calculate it. |
| 28 | Apply SRP to a new workflow and name which class changes for each requirement. |

**Week 2 readiness.** Proceed with in-place arrays and sorting, Open/Closed and vertical versus horizontal scaling. For the next assessment, give constraints upfront, allow concise answers and record independent answers, prompted corrections and supplied solutions separately. Compare the first attempt on a fresh example with the mistakes above.
