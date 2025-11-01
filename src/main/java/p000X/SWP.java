package p000X;

/* loaded from: classes11.dex */
public enum SWP {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DISMISSED_FULLSCREEN("DISMISSED_FULLSCREEN"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOWED("FOLLOWED"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    REACTED_TO_STORY("REACTED_TO_STORY"),
    /* JADX INFO: Fake field, exist only in values array */
    WATCH_VIDEO_FOR_SECONDS("WATCH_VIDEO_FOR_SECONDS");

    public final String serverValue;

    SWP(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
