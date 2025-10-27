package profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Photos {

    private final List<String> urls = new ArrayList<>();
    public static final int MAX_PHOTOS = 1;

    public void add(String url) {
        if (url == null || url.isBlank())
            throw new IllegalArgumentException("Photo URL cannot be blank.");
        if (urls.size() >= MAX_PHOTOS)
            throw new IllegalArgumentException("Cannot add more than " + MAX_PHOTOS + " photos.");
        urls.add(url.trim());
    }

    public void remove(String url) {
        if (url == null || url.isBlank())
            throw new IllegalArgumentException("Photo URL required to remove photo.");
        urls.remove(url.trim());
    }

    public List<String> getUrls() {
        return Collections.unmodifiableList(urls);
    }
}