package p000X;

/* loaded from: classes11.dex */
public enum SWO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    INLINE("INLINE"),
    /* JADX INFO: Fake field, exist only in values array */
    PLAYER_OVERLAY("PLAYER_OVERLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    SEPARATE_SECTION("SEPARATE_SECTION");

    public final String serverValue;

    SWO(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
