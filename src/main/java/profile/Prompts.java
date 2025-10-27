package profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Prompts {

    private final List<Prompt> items = new ArrayList<>();

    public void add(String question, String answer) {
        items.add(new Prompt(question, answer));
    }

    public void update(int index, String answer) {
        items.get(index).setAnswer(answer);
    }

    public void remove(int index) {
        items.remove(index);
    }

    public List<Prompt> getItems() {
        return Collections.unmodifiableList(items);
    }
}
