# Ticket API: HTTP and REST basics

Week 1 exercise (19–20 December 2026). This is a generic helpdesk example and doesn't describe any real system.

## Problem, scope and requirements

- Customers can **create** a ticket, **retrieve** one ticket by ID and **update** a ticket's title or status.
- Every request must identify the customer. The server keeps no session in memory (stateless).
- Out of scope: listing or searching tickets, deleting, attachments and the email confirmation flow (see the LLD [SRP ticket service](../../../lld/src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketService.java)).

## APIs and data model

`Ticket`: `id` (number, assigned by the server), `title` (at least one non-whitespace character) and `status` (`OPEN`, ...).

| Operation | Request line | Success |
|---|---|---|
| Create | `POST /api/tickets` | `201 Created`, `Location` header, created ticket in the body |
| Retrieve | `GET /api/tickets/{id}` | `200 OK`, ticket in the body |
| Update some fields | `PATCH /api/tickets/{id}` | `200 OK` with the updated ticket, or `204 No Content` |

Paths use a plural **collection** (`/api/tickets`), with an ID appended to identify one item (`/api/tickets/101`). PATCH changes only the fields that are sent. PUT would replace the whole representation.

### Create exchange

```http
POST /api/tickets HTTP/1.1
Host: helpdesk.example.com
Authorization: Bearer <token>
Content-Type: application/json
Accept: application/json

{"title": "Unable to log in"}
```

```http
HTTP/1.1 201 Created
Content-Type: application/json
Location: /api/tickets/101

{"id": 101, "title": "Unable to log in", "status": "OPEN"}
```

| Header | Direction | Meaning |
|---|---|---|
| `Content-Type` | Request and response | Format of **this message's body** |
| `Accept` | Request | Response formats the client is willing to receive |
| `Location` | Response | URL of the newly created resource (or a redirect target). It carries no method |
| `Authorization` | Request | Proof of identity, sent on every request because the server is stateless |
| `Host` | Request | Required in HTTP/1.1. Names the target server |

## Request flow

```mermaid
sequenceDiagram
    participant C as Client
    participant S as Ticket API
    participant DB as Ticket store
    C->>S: POST /api/tickets (Authorization, JSON title)
    S->>S: Authenticate token (401 if missing or expired)
    S->>S: Parse JSON (400 if malformed)
    S->>S: Validate title (400/422 if blank)
    S->>DB: Save ticket
    DB-->>S: id = 101
    S-->>C: 201 Created, Location: /api/tickets/101, ticket JSON
```

## Failure handling and security

| Situation | Status | Why |
|---|---|---|
| Body isn't parseable, e.g. `{"title": ` or non-JSON sent as JSON | `400 Bad Request` | Malformed: the server can't read the request |
| JSON parses but a value breaks a rule, e.g. a blank title or an invalid email | `422 Unprocessable Content` (many APIs use `400`) | Well-formed but semantically invalid |
| `GET /api/tickets/999` and the ticket doesn't exist | `404 Not Found` | Never `200` with an error body: clients, monitoring and caches read the status line |
| No token, or an expired one | `401 Unauthorized` | Not authenticated |
| Valid token, but the ticket belongs to another customer | `403 Forbidden` (or `404` to avoid revealing that the ticket exists) | Authenticated but not allowed |

**Statelessness.** The client logs in once with credentials and receives a token. Every later request sends `Authorization: Bearer <token>` in a header. Credentials aren't sent in the body, and GET requests normally have no body. Because no server remembers sessions, any server behind a load balancer can handle any request (see Week 2, horizontal scaling).

## Trade-offs and alternatives

- **400 vs 422 for validation:** 422 is more precise, while a single 400 is simpler. Pick one convention and keep it consistent.
- **403 vs 404 for another customer's ticket:** 403 is clearer for debugging, while 404 avoids leaking that the ticket exists.
- **PATCH response:** returning the updated ticket (200) saves the client a follow-up GET, while 204 keeps responses smaller.

## Interview follow-ups

- Why is a missing ticket 404 rather than 200 with an error message?
- Where does identity go in a stateless API, and why a token rather than the password?
- What's the difference between `Content-Type` and `Accept`? What does `Location` point to after a POST?
- Repeating `DELETE /api/tickets/101` can return 204 and then 404. Why is DELETE still idempotent?
