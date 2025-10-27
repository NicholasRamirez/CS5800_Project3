package profile;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collections;

public class ValidationResult {

    private boolean ok;
    private final Map<String, String> errors = new LinkedHashMap<>();

    public static ValidationResult success() {
        var validate = new ValidationResult();
        validate.ok = true;
        return validate;
    }

    public static ValidationResult failure() {
        var validate = new ValidationResult();
        validate.ok = false;
        return validate;
    }

    public ValidationResult addError(String field, String message) {
        ok = false;
        errors.put(field, message);
        return this;
    }

    public boolean isOk() {
        return ok;
    }

    public Map<String, String> getErrors() {
        return Collections.unmodifiableMap(errors);
    }
}