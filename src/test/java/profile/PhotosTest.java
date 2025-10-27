package profile;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;


public class PhotosTest {

    @Test
    void addingValidPhotoStoresItInList() {
        var photos = new Photos();
        photos.add("https://example.com/pic/jpg");
        assertEquals(List.of("https://example.com/pic/jpg"), photos.getUrls());
    }

     @Test
    void addingBlankOrNullPhotoThrowsError() {
        var photos = new Photos();
         assertThrows(IllegalArgumentException.class, () -> photos.add(""));
         assertThrows(IllegalArgumentException.class, () -> photos.add("  "));
         assertThrows(IllegalArgumentException.class, () -> photos.add(null));
     }

     @Test
    void addingMoreThanOnePhotoThrowsError() {
        var photos = new Photos();
        photos.add("https://example.com/pic1/jpg");
        assertThrows(IllegalArgumentException.class, () -> photos.add("https://example.com/pic2/jpg"));
    }

    @Test
    void removingExistingPhotoDeletesItFromList() {
        var photos = new Photos();
        photos.add("https://example.com/pic/jpg");
        photos.remove("https://example.com/pic/jpg");
        assertTrue(photos.getUrls().isEmpty());
    }

    @Test
    void removingBlankOrNullPhotoThrowsError() {
        var photos = new Photos();
        assertThrows(IllegalArgumentException.class, () -> photos.remove(""));
        assertThrows(IllegalArgumentException.class, () -> photos.remove("  "));
        assertThrows(IllegalArgumentException.class, () -> photos.remove(null));
    }

    @Test
    void photoListCannotBeModifiedDirectly() {
        var photos = new Photos();
        photos.add("https://example.com/pic/jpg");
        var urls = photos.getUrls();
        assertThrows(UnsupportedOperationException.class, () -> urls.add("https://example.com/pic/jpg"));
    }
}