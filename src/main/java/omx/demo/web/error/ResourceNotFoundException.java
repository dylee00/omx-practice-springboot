package omx.demo.web.error;

import org.springframework.http.HttpStatus;

import java.util.Map;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String resource, Object id) {
        super(
                "RESOURCE_NOT_FOUND",
                resource + " not found",
                HttpStatus.NOT_FOUND,
                Map.of("resource", resource, "id", id)
        );
    }
}
