package profile;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PromptsTest {

    @Test
    void addingPromptStoresQuestionAndAnswer() {
        var prompts = new Prompts();
        prompts.add("My favorite programming language is", "Java because its awesome");
        assertEquals(1, prompts.getItems().size());
        assertEquals("My favorite programming language is", prompts.getItems().get(0).getQuestion());
        assertEquals("Java because its awesome", prompts.getItems().get(0).getAnswer());
    }

    @Test
    void addingBlankquestionOrAnswerThrowsError() {
        var prompts = new Prompts();
        // Blank question
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add("", "answer"));
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add(" ", "answer"));
        // Blank answer
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add("Question", ""));
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add("Question", " "));
        // Nulls
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add(null, "answer"));
        assertThrows(IllegalArgumentException.class, () ->
                prompts.add("Question", null));
    }

    @Test
    void updatingPromptChangesAnswer() {
        var prompts = new Prompts();
        prompts.add("My current side project is", "A dating app");
        prompts.update(0, "A mobile game");
        assertEquals("A mobile game", prompts.getItems().get(0).getAnswer());
    }

    @Test
    void updatingWithInvalidIndexThrowsError() {
        var prompts = new Prompts();
        prompts.add("A random fact I love is", "Mitochondria is powerhouse of cell");
        assertThrows(IndexOutOfBoundsException.class, () ->
                prompts.update(-1, "nope"));
        assertThrows(IndexOutOfBoundsException.class, () ->
                prompts.update(5, "nope"));
    }

    @Test
    void updatingWithBlankAnswerThrowsError() {
        var prompts = new Prompts();
        prompts.add("Dating me is like", "Heaven");
        assertThrows(IllegalArgumentException.class, () ->
                prompts.update(0, ""));
        assertThrows(IllegalArgumentException.class, () ->
                prompts.update(0, " "));
        assertThrows(IllegalArgumentException.class, () ->
                prompts.update(0, null));
    }

    @Test
    void removingPromptRemovesItFromList() {
        var prompts = new Prompts();
        prompts.add("My current side project is", "A dating app");
        prompts.remove(0);
        assertTrue(prompts.getItems().isEmpty());
    }

    @Test
    void removingWithInvalidIndexThrowsError() {
        var prompts = new Prompts();
        assertThrows(IndexOutOfBoundsException.class, () ->
                prompts.remove(0));
        prompts.add("Do you agree or disagree that", "Tabs > spaces");
        assertThrows(IndexOutOfBoundsException.class, () ->
                prompts.remove(2));
        assertThrows(IndexOutOfBoundsException.class, () ->
                prompts.remove(-1));
    }

    @Test
    void promptItemsListCannotBeModifiedDirectly() {
        var prompts = new Prompts();
        prompts.add("My current side project is", "A dating app");
        List<Prompt> view = prompts.getItems();
        assertThrows(UnsupportedOperationException.class, () ->
                view.add(new Prompt("I enjoy", "Coding in a terminal")));
    }

    @Test
    void presetPromptsAreAvailableForSelection() {
        var presets = Prompt.getPresetPrompts();
        assertFalse(presets.isEmpty());
        assertTrue(Prompt.isPresetPrompt(presets.get(0)));
        assertFalse(Prompt.isPresetPrompt("This is not a prompt"));
    }
}