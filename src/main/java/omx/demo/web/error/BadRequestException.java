package omx.demo.web.error;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class BadRequestException extends ApiException {

    public BadRequestException(String code, String message, Map<String, Object> details) {
        super(code, message, HttpStatus.BAD_REQUEST, details);
    }
}
