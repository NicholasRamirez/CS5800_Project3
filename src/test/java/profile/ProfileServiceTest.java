package profile;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;

public class ProfileServiceTest {

    private static ProfileInformation validProfile() {
        return new ProfileInformation("Nick", LocalDate.now().minusYears(23));
    }

    private static Photos onePhoto() {
        var photo  = new Photos();
        photo.add("https://img/1.jpg");
        return photo;
    }

    private static Prompts onePrompt() {
        var prompt =  new Prompts();
        prompt.add(Prompt.getPresetPrompts().get(0), "Answer");
        return prompt;
    }

    // Tests

    @Test
    void creatingProfileStoresItAndAnyAssociations() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        var info = validProfile();
        info.setPhotos(onePhoto());
        info.setPrompts(onePrompt());

        profileService.createProfileInformation(id, info);

        assertTrue(profileService.getProfile(id).isPresent());
        assertTrue(profileService.getPhotos(id).isPresent());
        assertTrue(profileService.getPrompts(id).isPresent());
    }

    @Test
    void creatingProfileTwiceForSameUserThrows() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        profileService.createProfileInformation(id, validProfile());
        assertThrows(IllegalStateException.class, () ->
                profileService.createProfileInformation(id, validProfile()));
    }

    @Test
    void updatingProfileWithoutExistingProfileThrows() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        assertThrows(IllegalStateException.class, () ->
                profileService.updateProfileInformation(id, validProfile()));
    }

    @Test
    void updatingPhotosRequiresExistingProfile() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        assertThrows(IllegalStateException.class, () ->
                profileService.updatePhotos(id, onePhoto()));

        profileService.createProfileInformation(id, validProfile());
        profileService.updatePhotos(id, onePhoto());
        assertTrue(profileService.getPhotos(id).isPresent());
    }

    @Test
    void updatingPromptsRequiresExistingProfile() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        assertThrows(IllegalStateException.class, () ->
                profileService.updatePrompts(id, onePrompt()));

        profileService.createProfileInformation(id, validProfile());
        profileService.updatePrompts(id, onePrompt());
        assertTrue(profileService.getPrompts(id).isPresent());
    }

    // Validation of profile data

    @Test
    void validateProfileReturnsFailureForNullProfile() {
        var profileService = new ProfileService();
        var result = profileService.validateProfile(null);
        assertFalse(result.isOk());
        assertTrue(result.getErrors().containsKey("Profile"));
    }

    @Test
    void validateProfileReportsNameBirthdayHeightCityIssues() {
        var profileService = new ProfileService();

        var info = new ProfileInformation("Nick", LocalDate.now().minusYears(23));
        info.update(null, null, null, null, null, null, -1, " ");

        var result = profileService.validateProfile(info);
        assertFalse(result.isOk());
        assertTrue(result.getErrors().containsKey("Height"));
        assertTrue(result.getErrors().containsKey("City"));
    }

    // Discoverability rule

    @Test
    void profileIsNotDiscoverableUntilValidWithPhotoAndPrompt() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();

        // Nothing yet
        assertFalse(profileService.validateBeforeDiscoverable(id));

        profileService.createProfileInformation(id, validProfile());
        assertFalse(profileService.validateBeforeDiscoverable(id));

        profileService.updatePhotos(id, onePhoto());
        assertFalse(profileService.validateBeforeDiscoverable(id));

        profileService.updatePrompts(id, onePrompt());
        assertFalse(profileService.validateBeforeDiscoverable(id));
    }

    @Test
    void nullUserIdThrowsForCreateUpdateAndDiscoverability() {
        var profileService = new ProfileService();
        var info = validProfile();

        assertThrows(IllegalStateException.class, () ->
                profileService.createProfileInformation(null, info));
        assertThrows(IllegalStateException.class, () ->
                profileService.updatePhotos(null, new Photos()));
        assertThrows(IllegalStateException.class, () ->
                profileService.validateBeforeDiscoverable(null));
    }

    @Test
    void nullComponentsThrowOnUpdate() {
        var profileService = new ProfileService();
        var id = UUID.randomUUID();
        profileService.createProfileInformation(id, validProfile());

        assertThrows(IllegalStateException.class, () ->
                profileService.updatePhotos(id, null));
        assertThrows(IllegalStateException.class, () ->
                profileService.updatePrompts(id, null));
    }
}