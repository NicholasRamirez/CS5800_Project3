package profile;

import java.time.LocalDate;
import java.time.Period;
import java.util.EnumSet;
import java.util.Set;

public class ProfileInformation {

    private String name;
    private LocalDate birthday;
    private GenderType genderType = GenderType.UNSPECIFIED;
    private Set<GenderType> interestedIn = EnumSet.noneOf(GenderType.class);
    private PronounsType pronounsType = PronounsType.UNSPECIFIED;
    private RelationshipIntentType relationshipIntent = RelationshipIntentType.UNDECIDED;
    private int height;
    private String city;

    private Photos photos;
    private Prompts prompts;

    public ProfileInformation(String name, LocalDate birthday) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required.");
        if (birthday == null)
            throw new IllegalArgumentException("Birthday is required.");
        if (!isAtLeast18(birthday))
            throw new IllegalArgumentException("User must be at least 18 years old.");

        this.name = name.trim();
        this.birthday = birthday;
    }

    public void update(String name, LocalDate birthday, GenderType genderType,
                       Set<GenderType> interestedIn, PronounsType pronounsType,
                       RelationshipIntentType relationshipIntent, Integer height, String city) {

        if (name != null && !name.isBlank())
            this.name = name.trim();
        if (birthday != null) {
            if (!isAtLeast18(birthday))
                throw new IllegalArgumentException("User must be at least 18 years old.");
            this.birthday = birthday;
        }

        if (genderType != null)
            this.genderType = genderType;
        if (interestedIn != null)
            this.interestedIn = EnumSet.copyOf(interestedIn);
        if (pronounsType != null)
            this.pronounsType = pronounsType;
        if (relationshipIntent != null)
            this.relationshipIntent = relationshipIntent;
        if (height != null && height >= 0)
            this.height = height;
        if (city != null && !city.isBlank())
            this.city = city.trim();
    }

    private static boolean isAtLeast18(LocalDate birthday) {
        return Period.between(birthday, LocalDate.now()).getYears() >= 18;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public GenderType getGenderType() {
        return genderType;
    }

    public Set<GenderType> getInterestedIn() {
        return interestedIn;
    }

    public PronounsType getPronounsType() {
        return pronounsType;
    }

    public RelationshipIntentType getRelationshipIntent() {
        return relationshipIntent;
    }

    public int getHeight() {
        return height;
    }

    public String getCity() {
        return city;
    }

    public Photos getPhotos() {
        return photos;
    }

    public Prompts getPrompts() {
        return prompts;
    }

    public void setPhotos(Photos photos) {
        this.photos = photos;
    }

    public void setPrompts(Prompts prompts) {
        this.prompts = prompts;
    }
}