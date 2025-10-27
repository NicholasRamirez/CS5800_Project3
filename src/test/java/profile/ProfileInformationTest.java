package profile;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;
import java.util.EnumSet;
import java.time.LocalDate;

public class ProfileInformationTest {

    @Test
    void creatingProfileWithValidDataStoresValues() {
        var profile = new ProfileInformation("Nick", LocalDate.now().minusYears(23));
        assertEquals("Nick", profile.getName());
        assertEquals(GenderType.UNSPECIFIED, profile.getGenderType());
        assertTrue(profile.getInterestedIn().isEmpty());
    }

    @Test
    void creatingProfileWithBlankOrMissingNameThrowsError() {
        assertThrows(IllegalArgumentException.class, () ->
                new ProfileInformation("", LocalDate.now().minusYears(23)));
        assertThrows(IllegalArgumentException.class, () ->
                new ProfileInformation(" ", LocalDate.now().minusYears(23)));
        assertThrows(IllegalArgumentException.class, () ->
                new ProfileInformation(null, LocalDate.now().minusYears(23)));
    }

    @Test
    void creatingProfileWithNullOrUnderageBirthdayThrowsError() {
        assertThrows(IllegalArgumentException.class, () ->
                new ProfileInformation("Nick", null));
        assertThrows(IllegalArgumentException.class, () ->
                new ProfileInformation("Nick", LocalDate.now().minusYears(17)));
    }

    @Test
    void updatingProfileChangesOnlyProvidedFields() {
        var profile = new ProfileInformation("Nick", LocalDate.now().minusYears(23));

        profile.update(
                "Nick",
                null,
                GenderType.MALE,
                EnumSet.of(GenderType.MALE),
                PronounsType.SHE_HER,
                RelationshipIntentType.LONG_TERM,
                165,
                "Los Angeles"
        );

        assertEquals("Nick", profile.getName());
        assertEquals(GenderType.MALE, profile.getGenderType());
        assertEquals(Set.of(GenderType.MALE), profile.getInterestedIn());
        assertEquals(PronounsType.SHE_HER, profile.getPronounsType());
        assertEquals(RelationshipIntentType.LONG_TERM, profile.getRelationshipIntent());
        assertEquals(165, profile.getHeight());
        assertEquals("Los Angeles", profile.getCity());
    }

    @Test
    void updatingBirthdayToUnder18ThrowsError() {
        var profile = new ProfileInformation("Nick", LocalDate.now().minusYears(23));
        assertThrows(IllegalArgumentException.class, () ->
                profile.update(null, LocalDate.now().minusYears(17), null, null, null, null, null, null));
    }

    @Test
    void updatingWithNullFieldsDoesNotChangeExistingValues() {
        var profile = new ProfileInformation("Nick", LocalDate.now().minusYears(23));
        String oldName = profile.getName();
        LocalDate oldBirthday = profile.getBirthday();

        profile.update(null, null, null, null, null, null, null, null);
        assertEquals(oldName, profile.getName());
        assertEquals(oldBirthday, profile.getBirthday());
    }
}