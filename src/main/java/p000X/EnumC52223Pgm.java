package p000X;

/* renamed from: X.Pgm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52223Pgm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE("PRIVATE"),
    /* JADX INFO: Fake field, exist only in values array */
    PUBLIC("PUBLIC");

    public final String serverValue;

    EnumC52223Pgm(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
