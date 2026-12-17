package io.github.badrinathan.techclinic.lld.solid.srp;

public class EmailService {
    private final boolean providerAvailable;

    public EmailService(boolean providerAvailable) {
        this.providerAvailable = providerAvailable;
    }

    /** Print the subject and body on success. Return false if the provider is unavailable. */
    public boolean send(String subject, String body) {
        throw new UnsupportedOperationException("TODO: Simulate email delivery");
    }
}
