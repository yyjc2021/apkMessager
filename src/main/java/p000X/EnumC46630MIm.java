package p000X;

/* renamed from: X.MIm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46630MIm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    NO("NO"),
    YES("YES");

    public final String serverValue;

    EnumC46630MIm(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
