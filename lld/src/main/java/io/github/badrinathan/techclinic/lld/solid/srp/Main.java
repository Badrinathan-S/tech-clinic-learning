package io.github.badrinathan.techclinic.lld.solid.srp;

public class Main {
    public static void main(String[] args) {
        runExample(101, "Unable to log in", true, "Saved, confirmation sent");
        runExample(102, "Missing invoice", false, "Saved, confirmation failed");
        runExample(103, "   ", true, "Rejected, no ticket or email");
    }

    private static void runExample(int id, String title, boolean providerAvailable, String expected) {
        TicketRepository repository = new TicketRepository();
        TicketService service = new TicketService(repository, new EmailService(providerAvailable));

        System.out.printf("%nTicket #%d | Expected: %s%n", id, expected);
        try {
            System.out.println("Customer message: " + service.createTicket(id, title));
            System.out.println("Stored title: " + repository.findTitleById(id));
        } catch (UnsupportedOperationException unfinished) {
            System.out.println(unfinished.getMessage());
        }
    }
}
