package io.github.badrinathan.techclinic.lld.solid.srp;

public class TicketValidator {
    /** A valid title contains at least one non-whitespace character. */
    public boolean isValid(String title) {
        if (title == null || title.isBlank()) {
            return false;
        }
        return true;
    }
}
