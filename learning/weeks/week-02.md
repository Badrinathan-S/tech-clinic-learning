# Week 2 — In-place arrays, Open/Closed and scaling

**21–27 December 2026 · In progress** · [Roadmap](../../ROADMAP.md) · [Week 1 assessment](week-01.md#week-1-assessment)

Start with recall from memory. Use roughly 6 hours for arrays, 3 each for LLD and HLD and 30 minutes for revision. Adjust the order and duration to actual progress. If time is short, prioritize due recall and the current exercise before starting another.

## Arrays

An in-place operation changes the supplied array. Check each problem's output contract first. LC 977 asks for a result array. For each problem, state constraints, predict an edge case and try independently for 10–15 minutes. Explain what stays true during each iteration, why the loop ends and the time and extra space required.

| Problem | Difficulty | Self-check |
|---|---|---|
| [LC 27. Remove Element](https://leetcode.com/problems/remove-element/) | Easy | Explain the returned length. Try removing every element. |
| [LC 26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | Easy | Check a single element and repeated values. |
| [LC 283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Preserve the order of nonzero values. Try trailing zeros. |
| [LC 88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | Respect the valid lengths. Try an empty second input. |
| [LC 977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/) | Easy | Explain how negatives affect order. Count output storage separately. |
| [LC 189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Check zero rotations and a rotation larger than the array. |
| [LC 75. Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | Try a missing color. Explain why the loop terminates. |

Trace bubble, selection and insertion sort on `[4, 2, 4, 1]`. Mark the two fours so you can see if their relative order changes. Compare passes, comparisons, writes and extra space. Repeat with sorted input.

## Flexible daily plan

| December | Recall and practice |
|---|---|
| 21 | Recall LC 1920 and LC 66. Attempt LC 27. Preview HTTPS, Open/Closed and scaling. |
| 22 | Recall HTTPS, 201 JSON, status codes, idempotency, LC 1295 and short-circuiting. Attempt LC 26. Trace bubble sort. |
| 23 | Recall LC 121, all-negative maximum and LC 485. Attempt LC 283. Identify what changes for SMS. |
| 24 | Attempt LC 88. Trace selection sort. Compare scaling one server up with adding servers. |
| 25 | Attempt LC 977. Trace insertion sort. Sketch notification responsibilities. |
| 26 | Attempt LC 189. Practice adding a channel and handling failure. Draw both scaling options. |
| 27 | Recall Two Sum, LC 1672 and ticket retries. Attempt LC 75. Compare sorts, choose a scaling metric and assess Week 2. |

For [Week 1 recall](week-01.md#recall-plan), try LC 66 on 929 and 99 and use a fresh permutation for LC 1920. On 22 December, recreate a ticket response and explain GET and repeated DELETE. Carry the invoice SRP retry into 28 December.

## LLD — Open/Closed Principle

Practice adding behavior while keeping working behavior stable. Start from the [Week 1 ticket service](../../lld/src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketService.java). Sketch a separate design for adding SMS alongside email. Which classes should change? Keep the existing email behavior and preserve the saved ticket if delivery fails. Walk through success, delivery failure and a request for a third channel. Explain what this flexibility costs.

## HLD — Vertical vs horizontal scaling

[Five-minute scaling recall](../../hld/fundamentals/scaling/recall.md) · Answer from memory before opening each explanation.

A ticket service slows down during peak traffic. Compare a larger server with several servers. Sketch both request paths in Mermaid. Identify what happens if a server fails, where ticket data lives, and what evidence would point to the database as the bottleneck. Explain the cost and availability trade-offs before choosing.

## Workplace application and assessment

Propose a way to reduce peak ticket creation delays. State the expected benefit and compare response time, failed requests and cost under the same workload. Keep predictions separate from measured outcomes.

At review, dry-run a fresh array, explain a channel change and defend a scaling choice. Compare with Week 1 on output contracts, edge cases and precise explanations. Record independent answers, prompts and successful retries separately.

## Session notes

### 21 December 2026 — Planning

Scheduled seven array problems, three sorting walkthroughs, the notification exercise, scaling comparison and pending recall. The assessment after midnight belongs to Week 1. No Week 2 attempts or study time recorded during planning. Start with LC 1920 and LC 66, then LC 27.

Recorded [coaching preferences](../../AGENTS.md#coaching-for-independence) in the project and the tracker’s Dashboard guide note. For the first array exercise, state constraints and the return contract before asking for a concise approach.

### 22 December 2026 — In-place arrays and recall

**Codex review.** Both Java implementations passed five examples each. Each scans the input once in O(n) time with O(1) extra space. The caller reads the first `k` positions of the original array. Leftover values beyond that prefix are irrelevant.

| Exercise | What happened | Meaning of `write` |
|---|---|---|
| [LC 27](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/inplace/LC27RemoveElement.java) | Proposed a separate array. Implemented the in-place version after a guided trace. | Next free slot. Copy, advance, then return the final count. At each copy, `write <= read` protects unread values. |
| [LC 26](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/inplace/LC26RemoveDuplicates.java) | Independently adapted the technique, traced duplicates and implemented it. Recognized the unsorted counterexample. | Last unique index. Sorted input groups duplicates. Advance before copying a new value. The count is `write + 1`. |

**Recall from Week 1**

- LC 1920. Recalled the encoding and traced two iterations independently. Needed help explaining division. For `new * n + old`, the constraint `0 <= old < n` makes the quotient the new value and the remainder the old one.
- LC 66. Initially missed the digit absorbing the carry and the O(1) best case. Correctly retried `[1, 8, 9, 9, 9]` in four visits. Allocate only if carry survives the entire traversal.
- LC 1295. Recalled division by ten. Corrected the loop to `value > 0` after a trace. Codex explained why at most six divisions per number gives O(n) for this input bound.
- Java. Explained why a true left operand skips the right side of `||`. Repeatedly predicted that `&&` evaluates both sides. Retry with a fresh example where the left side is false.
- HTTP. Recalled 201 and repeated DELETE. Identified GET after a prompt and predicted three tickets for three ordinary POSTs. Needed help returning the created ticket with its ID, original title, Location and Content-Type. Retry malformed JSON (400) and this API’s blank-title rule (422).
- HTTPS. Recalled DNS, TCP, TLS and hostname checks. Codex clarified the handshake, confidentiality and integrity. Include the response path on the next trace.

**Resume here.** Codex demonstrated Bubble Sort pass one on `[5, 3, 8, 2]`. Predict pass two from `[3, 5, 2, 8]` before checking notes. The marked-fours trace and the Open/Closed and scaling introductions remain pending.

**Recall plan.** On 23 December, prioritize short-circuiting, the 201 response and digit counting alongside existing recall. On 25 December, retry LC 27 from scratch, explain the different return values in LC 26 and LC 27, and revisit LC 1920, LC 66 and HTTPS. Use a small example first and move on after a successful explanation.

### 23 December 2026 — Move Zeroes and recall

**[LC 283](../../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/inplace/LC283MoveZeroes.java) · Codex review.** Proposed swapping independently. Starting `read` at 1 skipped the leading value in `[1, 0, 2, 0, 3]`. After a counterexample and a prompt about a value already in place, started both pointers at 0 and advanced both for each nonzero. Correctly traced the first two swaps and implemented the method. All six examples passed before and after moving `read++` out of the branches.

The first `write` positions contain the nonzero values seen so far in their original order. Any gap between `write` and `read` contains zeroes. Swapping the next nonzero into that gap moves a zero back. Every iteration advances `read`, giving O(n) time and O(1) extra space. LC 283 checks the whole array, including trailing zeroes.

**Recall**

- Independently explained why a false left operand skips the permission check in Java `&&`. This corrected yesterday’s prediction.
- Independently recalled 201, both header names, the created ticket fields and the API’s 400/422 distinction. Codex corrected the Location path to `/tickets/205` and added the missing JSON comma.
- Counted four divisions for 1000. Codex supplied `value > 0`. Chose the first element for an all-negative array but called the target a minimum. Recalled the final streak of three in LC 485 and when to update the maximum.

**Next session.** LC 121 remains due. On 24 December, retry LC 283 without notes, write a fresh 201 response and explain the digit loop condition. Recheck Java short-circuiting, maximum initialization and LC 485 on 26 December. Bubble Sort pass two, Open/Closed with SMS and the scaling introduction remain pending.

#### Continued 23–24 December 2026 · Stock profit, Open/Closed and scaling

**Codex review.** LC 121 oral retry completed. Independently recalled the running minimum, correct subtraction and final-day counterexample. This corrects the Week 1 subtraction mistake. No new Java run.

**LLD.** Independently proposed subclasses with an abstract send method. After a factory and registry demonstration, applied registration to payments and suggested a clear unsupported-method error. Codex explained that a missing HashMap key returns null and corrected the interface signature. Retry the declaration from memory. SRP separates reasons to change. OCP keeps the sending workflow stable when adding another channel. The Java exercise is still open.

**HLD.** Identified both scaling directions, single-server failure, hardware limits and a likely database bottleneck. Suggested indexing after a full scan was described. Shared sessions and the cost trade-off needed guidance. A valid shared session can survive an application server crash. Draw both designs and compare latency, failures and cost using the same load this weekend.

**Resume on 24 December.** Retry LC 283, the 201 response, digit loop and notification contract. Keep DSA practice last. Resume Bubble Sort pass two, LC 88 and selection sort as time allows. [Study notebook](../NOTES.md)
