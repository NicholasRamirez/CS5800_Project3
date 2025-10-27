package profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Prompt {

    private final String question;
    private String answer;

    public Prompt(String question, String answer) {
        if (question == null || question.isBlank())
            throw new IllegalArgumentException("Question is required");
        if (answer == null || answer.isBlank())
            throw new IllegalArgumentException("Answer is required");

        this.question = question.trim();
        this.answer = answer.trim();
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        if (answer == null || answer.isBlank())
            throw new IllegalArgumentException("Answer is required");
        this.answer = answer.trim();
    }

    private static final List<String> PRESET_PROMPTS = new ArrayList<>();
    static {
        PRESET_PROMPTS.add("My favorite programming language is");
        PRESET_PROMPTS.add("My million dollar startup idea is");
        PRESET_PROMPTS.add("The first program I ever wrote was");
        PRESET_PROMPTS.add("A tech tool I cannot live without is");
        PRESET_PROMPTS.add("My current side project is");
        PRESET_PROMPTS.add("A friend's review of me");
        PRESET_PROMPTS.add("A random fact I love is");
        PRESET_PROMPTS.add("My favorite hobby is");
        PRESET_PROMPTS.add("Dating me is like");
        PRESET_PROMPTS.add("Do you agree or disagree that");
    }

    public static List<String> getPresetPrompts() {
        return Collections.unmodifiableList(PRESET_PROMPTS);
    }

    public static boolean isPresetPrompt(String question) {
        return question != null && PRESET_PROMPTS.contains(question);
    }
}
