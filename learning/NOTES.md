# Engineering notebook

Read one section when you have five minutes. Weeks 1 and 2 cover the lessons so far. Weeks 3–30 are short previews based on the [roadmap](../ROADMAP.md). The [weekly plans](weeks/) hold practice history and assessment evidence.

| Start here | DSA | LLD | HLD |
|---|---|---|---|
| [Week 1](#week-1) | [Array basics](#array-basics) | [Single responsibility](#single-responsibility) | [HTTP and ticket creation](#http-and-ticket-creation) |
| [Week 2](#week-2) | [In-place arrays](#in-place-arrays) | [Open for extension](#open-for-extension) | [Scaling a ticket service](#scaling-a-ticket-service) |

**Read ahead** · [Weeks 3–6](#weeks-3-6) · [7–10](#weeks-7-10) · [11–14](#weeks-11-14) · [15–18](#weeks-15-18) · [19–22](#weeks-19-22) · [23–26](#weeks-23-26) · [27–30](#weeks-27-30)

## Week 1

### Array basics

Before the loop, ask what the method returns. Two Sum may ask for indices, while a variation asks whether a pair exists. The same reasoning can lead to different return types.

**What should survive the next iteration?** A running sum remembers everything so far. A streak remembers only the current run. A maximum remembers the best result even after the current run ends.

| Exercise | What to remember | Example worth revisiting |
|---|---|---|
| Maximum | Start with an actual value for a nonempty array. | The largest of `[-8,-3,-7]` is `-3`. Starting at zero invents an answer. |
| LC 1480 · Running Sum | Each position holds the total through that position. | `[2,1,4]` becomes `[2,3,7]`. |
| LC 1672 · Richest Customer Wealth | Reset the sum for each customer. Keep the best total across rows. | `[[2,3],[4,0]]` gives 5. |
| LC 485 · Max Consecutive Ones | A zero resets the current streak. Update the best as the streak grows. | `[1,0,1,1,1]` ends with the longest streak. Waiting for another zero loses it. |
| LC 1295 · Even Number of Digits | For positive integers, division by ten removes one digit. Continue while the value is positive. | `1000 → 100 → 10 → 1 → 0` takes four divisions. Zero itself has one digit if allowed. |

Each scan takes linear time in the number of entries with constant extra working space under the exercise bounds. LC 1295 allows at most six digits per number. Without that bound, count the digits processed.

**LC 121 · Best Time to Buy and Sell Stock.** For each possible sale, the cheapest earlier purchase gives the greatest profit. On `[8,3,6,1,5,4]`, buying at 3 and selling at 6 earns 3. A new low of 1 changes future opportunities. It doesn't erase that earlier profit. Selling at 5 then raises the best profit to 4. Buying at 1 and selling at 8 would require going back in time. One scan, O(n) time and O(1) extra space.

**LC 1 · Two Sum.** A map remembers earlier values and their indices. For `[3,3]` and target 6, the first 3 has no earlier partner. The second finds the first. Checking before inserting prevents pairing a value with itself. Average O(n) time and O(n) extra space.

**LC 66 · Plus One.** A carry travels left through trailing nines. On `[1,8,9,9,9]`, the three nines become zeros and the 8 absorbs the carry. Four digits were visited. On `[9,9]`, the carry survives and the result needs another slot. Best case O(1), worst case O(n).

**LC 1920 · Build Array from Permutation.** The value at one position tells you which position to read next. The challenge with overwriting is that a later read may need the original value. The in-place version packs two values into `new * n + old`. For `n = 5`, `new = 3` and `old = 2`, the packed number is 17. Integer division by 5 recovers 3 and remainder recovers 2. This works because the old value is between 0 and 4 and the packed number fits the integer type.

[Java examples](../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/) · [Week 1 sessions](weeks/week-01.md)

### Single responsibility

A class should have one reason to change. Imagine a ticket confirmation has the wrong subject. The formatter owns that wording. If the database changes, the repository owns storage. If blank titles become valid, the validator changes. If the steps must happen in a different order, the coordinating service changes.

**Java detail.** In `title == null || title.isBlank()`, a null title makes the first expression true, so Java skips the second. In `loggedIn && hasPermission()`, a false first expression skips the permission check. Both operators stop as soon as the result is known.

**Failure case.** The ticket saved and email failed. Give the customer the ticket ID. Retrying ticket creation risks a duplicate. Retry the confirmation separately. A proposed improvement is to persist delivery status and let a scheduled job revisit pending messages. Compare the percentage delivered within a fixed window before and after the change.

[Ticket responsibilities and class diagram](../lld/notes/solid/srp.md)

### HTTP and ticket creation

For a fresh HTTPS connection over TCP, DNS finds an address. TCP establishes a connection using SYN, SYN-ACK and ACK. TLS lets the client check the server identity and protects the exchanged data. The client sends an HTTP request. The server processes it and sends the response back over the protected connection.

A customer sends `POST /tickets` with a title. A possible successful response is

```http
HTTP/1.1 201 Created
Location: /tickets/205
Content-Type: application/json

{"id": 205, "title": "Cannot sign in"}
```

- **Location** points to the new resource. **Content-Type** describes the body being sent. **Accept** describes what the client wants back.
- In this exercise, malformed JSON gets **400**, a valid body with a blank title gets **422**, and a missing ticket gets **404**.
- **Idempotent** means repeating a request has the same intended effect as making it once. Repeating DELETE can return a different status while leaving the ticket absent. Repeating an ordinary POST after a timeout can create duplicates. A timeout alone doesn't tell you whether the server saved the ticket.

[Read the full ticket API example](../hld/fundamentals/http-rest/ticket-api.md)

## Week 2

### In-place arrays

In-place means writing into the supplied array. Start by asking how much of that array the caller will read.

| Exercise | Meaning of `write` | What the caller checks |
|---|---|---|
| LC 27 · Remove Element | Next free slot. Copy a kept value, then advance. | Return `write`. Only the first k positions matter. |
| LC 26 · Remove Duplicates | Last unique index in the nonempty sorted array. Advance before storing a new value. | Return `write + 1`. Equal values are adjacent because the input is sorted. |
| LC 283 · Move Zeroes | Next position for a nonzero. | Return `void`. Check the entire array, including trailing zeros. |

**Why starting at index zero matters.** In `[1,0,2,0,3]`, the leading 1 already belongs at the front. Counting it moves the next free position to index 1. The 2 fills that gap, then the 3 fills the next gap. The result is `[1,2,3,0,0]`. Skipping the first value could overwrite it. The read position advances every iteration, so the scan ends after n visits. All three methods use O(n) time and O(1) extra space.

**Sorting preview.** Bubble sort compares neighbours. A left-to-right pass moves a largest remaining value to the right. Selection sort chooses a smallest remaining value for the next position. Insertion sort fits the next item into an already sorted prefix. Mark equal items as `4a` and `4b` to see whether their order changes. The walkthroughs remain practice work.

[Java examples](../dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/inplace/) · [Week 2 practice](weeks/week-02.md)

### Open for extension

SRP asks **who owns this change?** The Open/Closed Principle asks **can I add a new variation while keeping the working flow stable?**

Suppose the ticket service already sends email. A customer now wants SMS. Both channels can agree on `void send(String message)` while doing different work. Java chooses the implementation on the actual object at runtime. This is polymorphism.

- An interface fits a shared contract. An abstract class can also hold common state or reusable implementation. Inheritance is one option.
- A factory can choose which object to create. A registry can map a channel name to an existing implementation. Adding WhatsApp still needs a class and registration. The ticket workflow can stay unchanged.
- For a plain Java HashMap, an absent key returns `null`. Handle that before calling `send`. If delivery fails after saving, preserve the ticket and report the delivery issue separately.

**Java reminder.** The implementation must expose `public void send(String message)`. A zero-argument `send()` is a different method. The annotation is spelled `@Override`. It helps the compiler catch a mismatch.

### Scaling a ticket service

**Scale up** by giving one server more CPU or memory. This can be simpler to operate, but upgrades may need downtime and eventually hit a hardware limit. One machine can still be a single point of failure.

**Scale out** by running the same application on several servers. A load balancer distributes requests. If one server fails, the others need enough capacity to take over. A single shared database can still bring down the service.

**Follow the login.** Server 1 creates a session. The next request lands on Server 2. If only Server 1 remembers the session, Server 2 cannot verify it. With a valid session ID from the browser and a healthy shared store such as Redis, Server 2 can continue the session. Users can stay logged in even when Server 1 crashes.

**Follow the delay.** App CPU at 30% and database CPU at 95% make the database worth investigating. Trace a slow request before buying hardware. If one lookup scans millions of rows, check its execution plan and whether an index could help. Indexes cost space and add work to writes. Compare latency, errors and cost at the same request rate.

[Try the four scaling questions](../hld/fundamentals/scaling/recall.md)

### Recall after the 23–24 December session

Stock profit. If the lowest price comes on the last day, can you pair it with an earlier sale? You spotted why this fails. Say the rule aloud before tracing a fresh example.

Java notifications. Try writing the email class from memory. Check the capital O in @Override, public visibility and the String message parameter. Explain what the caller should see when the registry has no matching channel.

Server failure. Answer the login question in one sentence. If the browser presents a valid session ID and the second server can read the shared session, the user can stay signed in.

Before buying hardware. You suggested indexing when a lookup scanned millions of rows. To test the idea, compare response times and failed requests under the same load. Check whether extra index maintenance slows ticket creation.

# Read ahead

These short introductions follow the planned sequence. They are independent study material. They do not record completed sessions.

## Weeks 3-6

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 3 | **Strings.** Java strings are immutable. Repeated edits create new values, so a builder can help when assembling long messages. | **Liskov substitution.** A replacement implementation must honour the promises callers rely on. A sender that silently discards every message breaks a promise to attempt delivery. | **Load balancers.** Health checks help route traffic away from failed instances. A process can be running while its API is unable to serve requests. |
| 4 | **Hashing.** A map associates a key with a value. Decide whether a repeated key should replace a value, increase a count or be ignored. | **Interface segregation.** A read-only report needs access to ticket data. It shouldn't have to implement deletion. | **Caching.** A cache saves repeated work. Decide how long an old ticket status may remain visible after an update. |
| 5 | **Two pointers.** Two positions move through data. The reasoning challenge is explaining which candidates each movement safely eliminates. | **Dependency inversion.** A ticket workflow can depend on a storage contract. The database adapter implements that contract. | **SQL and NoSQL.** Compare the queries, relationships and transaction guarantees your application needs. An index speeds selected reads at a write cost. |
| 6 | **Sliding window.** Keep a contiguous range and adjust what enters or leaves. A rolling minute of requests is one example. | **UML.** A class diagram shows who depends on whom. A sequence diagram shows who calls whom and in what order. | **Replication and sharding.** Replication copies data across machines. Sharding divides data between them. A replica may lag, while a busy shard may receive an uneven share of traffic. |

## Weeks 7-10

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 7 | **Prefix sums and matrices.** Cumulative totals make repeated range questions cheaper. A grid adds a second boundary to track. | **Creation patterns.** A factory chooses what to construct, a builder assembles options, and a singleton limits instances within a defined scope. | **CAP.** When parts of a distributed system lose contact, some operations may have to wait or fail to preserve a consistent view. |
| 8 | **Stack and queue.** Undo handles the latest action first. A basic waiting line serves the earliest arrival first. | **Adapter, decorator and facade.** Translate an incompatible interface, wrap an object with extra behaviour, or simplify access to several components. | **Messaging.** A producer publishes work for consumers. Consider what happens if a worker sends an email and crashes before acknowledging it. |
| 9 | **Monotonic structures.** Keep candidates in an ordered stack or queue. Explain why a discarded value cannot help a future query. | **Strategy, observer and state.** Choose an algorithm, notify interested listeners, or change behaviour as an object's state changes. | **Microservices and gateways.** A gateway can route client requests. Each service boundary also adds a network call that can fail. |
| 10 | **Binary search.** Each comparison should rule out part of an ordered search space. Check that the remaining interval always shrinks. | **Command and chain of responsibility.** Represent an action as an object or let a request pass through an ordered set of handlers. | **Rate limiting and CDNs.** A rate limit controls request volume. A CDN serves suitable content close to users. |

## Weeks 11-14

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 11 | **Binary search on answers.** Look for a threshold where a feasibility check switches once from false to true. | **Parking lot.** Separate space assignment, ticket issuance and pricing. Consider two cars arriving for the last space. | **Estimation.** Convert daily requests to requests per second, then consider peak demand separately. Keep units visible. |
| 12 | **Linked lists.** Nodes refer to other nodes. A changed link can make the remaining list unreachable. | **Library.** A title and a physical copy have different identities. Loans belong to individual copies. | **URL shortener.** A short code maps to a destination. Redirects may greatly outnumber new links, shaping the storage and caching choices. |
| 13 | **Recursion.** Each call handles a smaller instance. A base case stops the calls. Deep recursion consumes stack space. | **Vending machine.** The valid actions depend on the current state. Think about refunds when the selected item is unavailable. | **Notifications.** Separate accepting a request from delivering it. Track attempts and decide which failures deserve another try. |
| 14 | **Backtracking.** Try a choice, explore its consequences and undo it before exploring another branch. | **Elevator.** Assigning a lift and controlling its doors are separate responsibilities. State determines which movements are safe. | **Consistent hashing and IDs.** One problem is limiting key movement when servers change. Another is creating unique identifiers across writers. |

## Weeks 15-18

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 15 | **Tree traversal.** Breadth-first search visits levels. Depth-first search follows a branch before returning. | **Expense sharing (Splitwise).** Separate who paid from who owes a share. The shares should add up to the expense. | **Chat.** Sent, delivered and read describe different events. Decide which ones must survive a disconnect. |
| 16 | **Tree problems.** Decide what information a parent needs from each child. A leaf is the simplest place to test that rule. | **Seat booking.** A temporary hold can expire while payment is in progress. Make the outcome explicit. | **News feed.** Preparing feeds when posts arrive shifts work away from reads. A popular author makes that choice expensive. |
| 17 | **Binary search trees.** Ordering directs the search. A badly skewed tree can behave like a linked list. | **Threads and locks.** Two threads can both observe the last available seat. Protect the check and update as one operation. | **Distributed rate limiting.** Separate counters on each server can allow a user to exceed a global limit. |
| 18 | **Heaps.** A priority queue exposes the next highest-priority item without keeping every item in sorted order. | **Producer and consumer.** A bounded queue forces a decision when producers outrun workers. Shared initialization also needs coordination. | **Video streaming.** Splitting video into segments lets a player change quality as bandwidth varies. |

## Weeks 19-22

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 19 | **Graphs.** Vertices represent entities and edges represent relationships. Cycles make visited tracking important. | **Executors and futures.** An executor schedules tasks. A future represents an eventual result or failure. | **Search autocomplete.** Finding matching prefixes and ranking suggestions are separate jobs. |
| 20 | **Topological order.** Prerequisites must appear before dependents. A directed cycle prevents a valid ordering. | **Machine coding.** In a board game, separate movement rules from turn management. Keep rules easy to change. | **Ride sharing.** Nearby drivers can move or accept other rides while a match is being made. |
| 21 | **Shortest paths and union-find.** Travel cost and connectivity are different questions. A connected group alone tells you nothing about route length. | **LRU cache.** A successful access changes which entry counts as least recently used. Decide what happens at capacity. | **Helpdesk.** Connect ticket creation, assignment and notification. Identify which actions may finish after the customer receives an ID. |
| 22 | **Greedy choices and intervals.** A locally attractive choice needs a reason it preserves a good overall result. Define whether touching intervals overlap. | **Machine coding.** A logger routes events to destinations. A rate limiter decides whether an action is allowed at a given time. | **Monitoring.** Metrics show trends, logs record events and traces follow a request across components. |

## Weeks 23-26

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 23 | **One-dimensional dynamic programming.** Give each stored answer a clear meaning. Identify which earlier answers it needs. | **Timed parking lot.** Agree on the essential flow before adding vehicle types or pricing rules. | **File storage.** File bytes and metadata can live separately. Decide what a user sees if an upload stops halfway. |
| 24 | **Two-dimensional dynamic programming.** A state may need two coordinates, such as a grid row and column. Check the edges first. | **Grid game.** Separate move validation, turn order and win detection. | **Payments.** A timeout leaves the outcome uncertain. A repeated request should be recognizable as the same payment attempt. |
| 25 | **Knapsack and subsequences.** A budget limits choices. A subsequence preserves relative order even when elements are skipped. | **Hotel booking.** Availability spans dates. A checkout and the next check-in may share a day. | **Distributed cache.** Distributing keys creates questions about invalidation, uneven traffic and failure recovery. |
| 26 | **Dynamic programming on strings.** A pair of prefix lengths can describe how much of each string has been considered. Empty prefixes provide useful boundary cases. | **Pattern review.** Name the requirement that justified each abstraction and what it costs to maintain. | **Building blocks.** Trace a request through routing, caching and storage. Explain where a failure can delay the response. |

## Weeks 27-30

| Week | DSA | LLD | HLD |
|---|---|---|---|
| 27 | **Tries and bit manipulation.** A trie shares common prefixes. A bit mask represents independent yes-or-no flags compactly. | **Assessment.** Explain how a new requirement changes your classes. | **Building blocks.** Follow one request through the system and identify which components hold durable data. |
| 28 | **Mixed practice.** State a straightforward approach and its cost before optimizing. | **Mock design.** Clarify scope and walk through one success and one failure. | **Mock design.** Estimate traffic and justify the first scaling decision. |
| 29 | **Timed rounds.** Reserve time to test boundaries and explain termination. | **Mock machine coding.** Compare a fresh implementation with an earlier one. Identify a change you can now handle independently. | **Assessment.** Defend a trade-off and explain which measurement could change your mind. |
| 30 | **Final review.** Revisit earlier mistakes on fresh inputs and record where help was needed. | **Final mock.** Explain responsibilities, contracts and the impact of a requirement change. | **Final mock.** Walk through the architecture, the likely bottleneck and recovery after a failure. |
