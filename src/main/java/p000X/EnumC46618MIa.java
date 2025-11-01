package p000X;

/* renamed from: X.MIa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46618MIa {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED("EXPIRED"),
    /* JADX INFO: Fake field, exist only in values array */
    REVOKED("REVOKED"),
    /* JADX INFO: Fake field, exist only in values array */
    UNVERIFIED("UNVERIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    VALID("VALID");

    public final String serverValue;

    EnumC46618MIa(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
