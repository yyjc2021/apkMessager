package p000X;

/* renamed from: X.SWl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56803SWl {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_APPROVAL("NO_APPROVAL"),
    REQUIRE_APPROVAL("REQUIRE_APPROVAL");

    public final String serverValue;

    EnumC56803SWl(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
