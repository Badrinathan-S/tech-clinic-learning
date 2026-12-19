package io.github.badrinathan.techclinic.lld.solid.srp;

public class EmailFormatter {
    /** Include the ticket ID in the subject. */
    public String formatSubject(int id) {
        return "Ticket #" + id + " Confirmation";
    }

    /** Include the title in the confirmation message. */
    public String formatBody(String title) {
        return "Your ticket \"" + title + "\" has been confirmed.";
    }
}
