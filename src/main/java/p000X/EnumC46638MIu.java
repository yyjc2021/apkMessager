package p000X;

/* renamed from: X.MIu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46638MIu {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILURE("FAILURE"),
    SUCCESS("SUCCESS");

    public final String serverValue;

    EnumC46638MIu(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
