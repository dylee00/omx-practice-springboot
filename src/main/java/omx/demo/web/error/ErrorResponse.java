package omx.demo.web.error;

import java.util.Collections;
import java.util.Map;

public record ErrorResponse(String code, String message, Map<String, Object> details) {

    public ErrorResponse {
        details = details == null ? Collections.emptyMap() : details;
    }
}
