package profile;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class ValidationResultTest {

    @Test
    void successStartAsOkWithNoErrors() {
        var validResult = ValidationResult.success();
        assertTrue(validResult.isOk());
        assertTrue(validResult.getErrors().isEmpty());
    }

    @Test
    void failureStartsNotOkWithNoErrors() {
        var validResult = ValidationResult.failure();
        assertFalse(validResult.isOk());
        assertTrue(validResult.getErrors().isEmpty());
    }

    @Test
    void addingAnErrorMarksNotOkAndStoresMessage() {
        var validResult = ValidationResult.success()
                .addError("Name", "Name is required")
                .addError("Birthday", "Birthday is required");

        assertFalse(validResult.isOk());
        Map<String, String> errors = validResult.getErrors();
        assertEquals("Name is required", errors.get("Name"));
        assertEquals("Birthday is required", errors.get("Birthday"));
    }

    @Test
    void errorsMapIsUnmodifiable() {
        var validResult = ValidationResult.failure().addError("X", "Y");
        assertThrows(UnsupportedOperationException.class, () ->
                validResult.getErrors().put("new", "value"));
    }
}