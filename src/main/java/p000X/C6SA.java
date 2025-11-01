package p000X;

/* renamed from: X.6SA, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C6SA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    MEDIA_LABEL("MEDIA_LABEL"),
    MISINFORMATION("MISINFORMATION"),
    POST_COVER("POST_COVER"),
    POST_LABEL("POST_LABEL"),
    PRIVATE("PRIVATE"),
    SENSITIVE("SENSITIVE"),
    WARNING_SCREENS("WARNING_SCREENS");

    public final String serverValue;

    C6SA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
