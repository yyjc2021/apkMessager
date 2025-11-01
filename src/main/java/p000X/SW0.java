package p000X;

/* loaded from: classes11.dex */
public enum SW0 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COVER_AREA_AND_NAME_HIDDEN("COVER_AREA_AND_NAME_HIDDEN"),
    /* JADX INFO: Fake field, exist only in values array */
    COVER_AREA_HIDDEN("COVER_AREA_HIDDEN"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDED("EXPANDED"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_COVER_PHOTO_PROFILE_GLIMMER("NO_COVER_PHOTO_PROFILE_GLIMMER"),
    /* JADX INFO: Fake field, exist only in values array */
    SMALL_COVER_PHOTO_PROFILE_PICTURE_GLIMMER("SMALL_COVER_PHOTO_PROFILE_PICTURE_GLIMMER"),
    /* JADX INFO: Fake field, exist only in values array */
    SMALL_COVER_PHOTO_PROFILE_PICTURE_ROUNDED_CORNERS_GLIMMER("SMALL_COVER_PHOTO_PROFILE_PICTURE_ROUNDED_CORNERS_GLIMMER"),
    /* JADX INFO: Fake field, exist only in values array */
    SMALL_COVER_PHOTO_PROFILE_PICTURE_ROUNDED_CORNERS_WITH_NOTE_GLIMMER("SMALL_COVER_PHOTO_PROFILE_PICTURE_ROUNDED_CORNERS_WITH_NOTE_GLIMMER");

    public final String serverValue;

    SW0(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
