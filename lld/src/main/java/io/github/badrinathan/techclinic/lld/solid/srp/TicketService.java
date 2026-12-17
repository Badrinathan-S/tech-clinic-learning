package io.github.badrinathan.techclinic.lld.solid.srp;

public class TicketService {
    private final TicketValidator validator = new TicketValidator();
    private final EmailFormatter formatter = new EmailFormatter();
    private final TicketRepository repository;
    private final EmailService emailService;

    public TicketService(TicketRepository repository, EmailService emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    /**
     * Reject invalid titles without saving or sending email.
     * For a saved ticket, tell the customer its ID and whether confirmation succeeded.
     * An email failure must leave the ticket saved.
     */
    public String createTicket(int id, String title) {
        throw new UnsupportedOperationException("TODO: Coordinate ticket creation");
    }
}
