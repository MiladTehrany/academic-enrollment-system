package ir.enrolli.exception;


/**
 * Create by: Milad Tehrany
 * Date: 2/11/2026
 * Time: 9:13 PM
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
