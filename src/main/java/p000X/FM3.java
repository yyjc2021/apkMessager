package p000X;

/* loaded from: classes7.dex */
public enum FM3 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DECORATION_SMALL("DECORATION_SMALL"),
    /* JADX INFO: Fake field, exist only in values array */
    DECORATION_STANDARD("DECORATION_STANDARD"),
    /* JADX INFO: Fake field, exist only in values array */
    STORY_VIEWER_BACKGROUND("STORY_VIEWER_BACKGROUND"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_OF_HOME_BACKGROUND("TOP_OF_HOME_BACKGROUND");

    public final String serverValue;

    FM3(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
