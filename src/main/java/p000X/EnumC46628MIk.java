package p000X;

/* renamed from: X.MIk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46628MIk {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FULLSCREEN("FULLSCREEN"),
    /* JADX INFO: Fake field, exist only in values array */
    HEIGHT("HEIGHT"),
    WIDTH("WIDTH");

    public final String serverValue;

    EnumC46628MIk(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
