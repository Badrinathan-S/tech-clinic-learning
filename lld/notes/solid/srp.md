# Single Responsibility Principle · Ticket creation

20 December 2026 · [Java exercise](../../src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/TicketService.java) · [HTTP contract](../../../hld/fundamentals/http-rest/ticket-api.md)

Give each class one reason to change. Ask which requirement changed and which class owns that decision. A change to the email subject should leave ticket storage untouched.

| Requirement or change | Owner in the demo | Responsibility |
|---|---|---|
| Reject a missing or blank title | `TicketValidator` | Check the title before any side effects. In `title == null || title.isBlank()`, a true first condition skips the second. |
| Change how tickets are stored | `TicketRepository` | Save and find a title by ID. The current map overwrites duplicate keys, so the caller must supply a unique ID. |
| Change the confirmation wording | `EmailFormatter` | Build the subject and body. |
| Handle provider availability | `EmailService` | Simulate sending and return a boolean. Real inbox delivery is outside this demo. |
| Change the order of operations | `TicketService` | Validate, save, format, send and report the two outcomes. |

```mermaid
classDiagram
    TicketService --> TicketValidator : validates title
    TicketService --> TicketRepository : saves ticket
    TicketService --> EmailFormatter : prepares message
    TicketService --> EmailService : sends confirmation
```

## Walk through the outcomes

- **Invalid title.** Stop before saving or emailing.
- **Success.** Save the ticket, send confirmation and report the ID.
- **Email unavailable.** The saved ticket stays in the repository. The service reports the ID and the failed confirmation. Resubmitting the whole request could create a duplicate.

## Where would a new rule go?

Authentication identifies the caller. Authorization checks whether that caller may create tickets. Input validation checks the submitted fields. A monthly quota asks whether the plan still allows another ticket. In the proposed extension, `TicketService` checks the quota before calling `save`. The repository supplies stored data. The demo has no accounts or quota enforcement.

The service receives the repository and sender through its constructor. This lets [Main](../../src/main/java/io/github/badrinathan/techclinic/lld/solid/srp/Main.java) simulate provider failure. Keeping the send synchronous makes the flow easy to trace, but waiting on a slow provider increases response time.

**Workplace exercise left open.** After a save succeeds and notification fails, choose the HTTP response, customer message and recovery action. Explain how to measure notification failures and response latency.
