package az.ingress.msidtech.exception;

public class CustomException extends RuntimeException {

    public CustomException(String message) {
        super(message);
    }

    // 404
    public static class ResourceNotFoundException extends CustomException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }

    // 400
    public static class BadRequestException extends CustomException {
        public BadRequestException(String message) {
            super(message);
        }
    }

    // 403
    public static class ForbiddenException extends CustomException {
        public ForbiddenException(String message) {
            super(message);
        }
    }

    // BUSINESS RULE
    public static class BusinessRuleException extends CustomException {
        public BusinessRuleException(String message) {
            super(message);
        }
    }

    // DUPLICATE DATA
    public static class DuplicateResourceException extends CustomException {
        public DuplicateResourceException(String message) {
            super(message);
        }
    }

    // PAYMENT ERROR
    public static class PaymentException extends CustomException {
        public PaymentException(String message) {
            super(message);
        }
    }

    // METHOD
    public static class MethodNotAllowedException extends CustomException {
        public MethodNotAllowedException(String message) {
            super(message);
        }
    }
}