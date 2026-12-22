package mx.angelDL_.ghostly.api;

@Stable
public class GhostlyException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    @Stable
    public enum Reason {
        INVALID_KEY,
        KEY_TAKEN,
        ID_TAKEN,
        NOT_ENOUGH_MEMBERS,
        NOT_FOUND,
        LOCKED,
        NOT_OWNER,
        INVALID_PRIORITY,
        INVALID_RULE,
        LIMIT_EXCEEDED,
        EVENT_CANCELLED
    }

    private final Reason reason;

    public GhostlyException(Reason reason, String message) {
        super(message);
        this.reason = reason;
    }

    public GhostlyException(Reason reason, String message, Throwable cause) {
        super(message, cause);
        this.reason = reason;
    }

    public Reason getReason() {
        return reason;
    }
}
