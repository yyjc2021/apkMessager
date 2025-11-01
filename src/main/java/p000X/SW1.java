package p000X;

/* loaded from: classes11.dex */
public enum SW1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BIRTHDAY_WISHES("BIRTHDAY_WISHES"),
    /* JADX INFO: Fake field, exist only in values array */
    SINGLE_OVERLAY("SINGLE_OVERLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    SUGGESTED_OVERLAYS("SUGGESTED_OVERLAYS"),
    /* JADX INFO: Fake field, exist only in values array */
    TEMPORARY("TEMPORARY"),
    /* JADX INFO: Fake field, exist only in values array */
    UNIFIED_MEDIA_GALLERY("UNIFIED_MEDIA_GALLERY");

    public final String serverValue;

    SW1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
