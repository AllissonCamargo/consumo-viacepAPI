package exceptions;

import java.io.Serial;

public class ApiException extends RuntimeException{
    @Serial
    private final long serialVersionUID = 1L;

    public ApiException (String msg) {
        super(msg);
    }
}
