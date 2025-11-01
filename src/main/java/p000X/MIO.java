package p000X;

/* loaded from: classes9.dex */
public enum MIO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_SHORTS_FRIENDS_EXCEPT("FB_SHORTS_FRIENDS_EXCEPT"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_STORIES_FRIENDS_EXCEPT("FB_STORIES_FRIENDS_EXCEPT"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_STORIES_SPECIFIC_FRIENDS("FB_STORIES_SPECIFIC_FRIENDS"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS_EXCEPT("FRIENDS_EXCEPT"),
    /* JADX INFO: Fake field, exist only in values array */
    SOUNDBITES_FRIENDS_EXCEPT("SOUNDBITES_FRIENDS_EXCEPT"),
    /* JADX INFO: Fake field, exist only in values array */
    SPECIFIC_FRIENDS("SPECIFIC_FRIENDS");

    public final String serverValue;

    MIO(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
