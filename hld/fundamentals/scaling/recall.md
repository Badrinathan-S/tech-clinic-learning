# Scaling a ticket service · Week 2

**Five-minute recall.** Answer aloud before opening each answer. If you get stuck, read that answer, close it and explain it again in your own words. Retry the hardest question tomorrow.

## 1. A single application server is running out of CPU. What are your two options?

<details>
<summary>Check the terms and trade-offs</summary>

| | Vertical scaling · scale up | Horizontal scaling · scale out |
|---|---|---|
| Change | Give the server more resources, such as 4 → 8 CPU cores | Run the same application on more servers |
| Benefit | Simple deployment, fewer components to manage | Share traffic and potentially survive a server failure |
| Cost or limit | Hardware ceiling, possible upgrade downtime | Request routing, coordinated deployments and session management |

For a small startup, one affordable server may meet demand. Upgrade when measurements justify it. If the service must survive a server failure, a bigger single server still leaves that risk.

</details>

## 2. Server 1 handles login and crashes. Server 2 receives the next request. Will the user need to log in again?

<details>
<summary>Trace the session</summary>

A **load balancer** routes requests to available application servers. Each has its own memory. Even if Server 2 knows Server 1 exists, it cannot directly read Server 1’s local session.

- **Local session only.** Server 2 cannot verify the login from its own memory.
- **Shared session store.** The browser sends a session ID. Server 2 uses it to retrieve the session from Redis. If the session is valid and accessible, **no fresh login is needed**.

The application servers are **stateless** with respect to sessions. Session data still exists in Redis. The shared database holds the tickets.

</details>

## 3. Does a second application server guarantee availability?

<details>
<summary>Check the failure path</summary>

No. Traffic must reach a healthy server with enough spare capacity. A **single point of failure (SPOF)** is a component whose failure alone can stop the service. A lone load balancer or database could still be one. A failed session store could block authenticated requests.

</details>

## 4. App CPU is 30%, database CPU is 95%, and creating a ticket takes six seconds. Where would you spend ₹5 lakh?

<details>
<summary>Check the investigation order</summary>

First find the **bottleneck**, the part limiting performance. High database CPU is a clue. Trace a slow request to see where the six seconds go. Adding an app server could send even more work to the database.

If a frequent lookup scans millions of rows for one ticket, inspect its **execution plan**, which shows how the database finds rows. Check whether a suitable index exists. An index can speed up lookups but takes storage and adds work to writes.

Compare the same workload before and after the change. Track ticket creation time, failed requests, database CPU and cost. Consider more database capacity if the measured problem remains. These numbers are a practice scenario.

</details>

## Weekend practice

Draw both request paths from memory in Mermaid. Mark where tickets and sessions live. Cross out one server and explain what happens to the next request. Then give a 30-second recommendation covering cost, failure risk and one measurement that would change your choice.

[Return to the Week 2 plan](../../../learning/weeks/week-02.md)
