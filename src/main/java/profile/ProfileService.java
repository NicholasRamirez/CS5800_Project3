package profile;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;

public class ProfileService {

    private final Map<UUID, ProfileInformation> profileStore = new HashMap<>();
    private final Map<UUID, Photos> photoStore = new HashMap<>();
    private final Map<UUID, Prompts> promptsStore = new HashMap<>();

    public void createProfileInformation(UUID userId, ProfileInformation profileInfo) {
        requireUserId(userId);
        requireNonNull(profileInfo, "profileInfo");
        if (profileStore.containsKey(userId)) {
            throw new IllegalStateException("Profile already exists");
        }
        profileStore.put(userId, profileInfo);

        if (profileInfo.getPhotos() != null)
            photoStore.put(userId, profileInfo.getPhotos());
        if (profileInfo.getPrompts() != null)
            promptsStore.put(userId, profileInfo.getPrompts());
    }

    public void updateProfileInformation(UUID userId, ProfileInformation profileInfo) {
        requireUserId(userId);
        requireNonNull(profileInfo, "profileInfo");
        ensureProfileExists(userId);

        profileStore.put(userId, profileInfo);
        if (profileInfo.getPhotos() != null)
            photoStore.put(userId, profileInfo.getPhotos());
        if (profileInfo.getPrompts() != null)
            promptsStore.put(userId, profileInfo.getPrompts());
    }

    public void updatePhotos(UUID userId, Photos photos) {
        requireUserId(userId);
        requireNonNull(photos, "photos");
        ensureProfileExists(userId);
        photoStore.put(userId, photos);
    }

    public void updatePrompts(UUID userId, Prompts prompts) {
        requireUserId(userId);
        requireNonNull(prompts, "prompts");
        ensureProfileExists(userId);
        promptsStore.put(userId, prompts);
    }

    public ValidationResult validateProfile(ProfileInformation profile) {
        if (profile == null)
            return ValidationResult.failure().addError("Profile", "profileInfo is null.");

        var validationResult = ValidationResult.success();

        if (profile.getName() == null || profile.getName().isEmpty())
            validationResult.addError("Name", "Name is required.");

        if (profile.getBirthday() == null) {
            validationResult.addError("Birthday", "Birthday is required.");
        } else {
            int age = Period.between(profile.getBirthday(), LocalDate.now()).getYears();
            if (age < 18)
                validationResult.addError("Age", "User must be at least 18 years old.");
        }

        if (profile.getHeight() <= 0) {
            validationResult.addError("Height", "Height is required.");
        }

        if (profile.getCity() == null || profile.getCity().isBlank()) {
            validationResult.addError("City", "City is required.");
        }

        return validationResult;
    }

    // Profile will be validated based upon necessary information
    public boolean validateBeforeDiscoverable(UUID userId) {
        requireUserId(userId);
        var info = profileStore.get(userId);
        if (info == null)
            return false;

        if (!validateProfile(info).isOk())
            return false;

        var photos = photoStore.get(userId);
        if (photos == null || photos.getUrls().isEmpty())
            return false;

        var prompts = promptsStore.get(userId);
        if (prompts == null || prompts.getItems().isEmpty())
            return false;

        return true;
    }

    private static void requireUserId(UUID userId) {
        if (userId == null)
            throw new IllegalStateException("userId cannot be null.");
    }

    private static void requireNonNull(Object obj, String name) {
        if (obj == null)
            throw new IllegalStateException(name + " cannot be null.");
    }

    private void ensureProfileExists(UUID userId) {
        if (!profileStore.containsKey(userId)) {
            throw new IllegalStateException("Profile does not exist.");
        }
    }

    // Getters for Testing
    public Optional<ProfileInformation> getProfile(UUID userId) {
        return Optional.ofNullable(profileStore.get(userId));
    }

    public Optional<Photos> getPhotos(UUID userId) {
        return Optional.ofNullable(photoStore.get(userId));
    }

    public Optional<Prompts> getPrompts(UUID userId) {
        return Optional.ofNullable(promptsStore.get(userId));
    }
}