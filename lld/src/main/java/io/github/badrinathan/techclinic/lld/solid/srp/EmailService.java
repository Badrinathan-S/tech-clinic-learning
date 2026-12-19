package io.github.badrinathan.techclinic.lld.solid.srp;

public class EmailService {
    private final boolean providerAvailable;

    public EmailService(boolean providerAvailable) {
        this.providerAvailable = providerAvailable;
    }

    /** Print the subject and body on success. Return false if the provider is unavailable. */
    public boolean send(String subject, String body) {
        if(providerAvailable) {
            System.out.println("Sending email...");
            System.out.println("Subject: " + subject);
            System.out.println("Body: " + body);
            return true;
        } 
        System.out.println("Email provider unavailable.");
        return false;
    }
}
