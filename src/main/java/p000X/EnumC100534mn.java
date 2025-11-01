package p000X;

/* renamed from: X.4mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC100534mn {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILURE("FAILURE"),
    SUCCESS("SUCCESS");

    public final String serverValue;

    EnumC100534mn(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
