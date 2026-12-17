package io.github.badrinathan.techclinic.lld.solid.srp;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {
    private final Map<Integer, String> tickets = new HashMap<>();

    /** Store the title under the supplied unique ticket ID. */
    public void save(int id, String title) {
        throw new UnsupportedOperationException("TODO: Save the ticket");
    }

    /** Return the title, or null if the ticket is missing. */
    public String findTitleById(int id) {
        throw new UnsupportedOperationException("TODO: Look up the ticket");
    }
}
