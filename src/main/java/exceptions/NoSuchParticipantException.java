package exceptions;

@SuppressWarnings("serial")
public class NoSuchParticipantException extends Exception {

    String exception;

    public NoSuchParticipantException(String exception) {
        this.exception = exception;
    }

    public String getExceptionMsg() {
        return exception;
    }
}
