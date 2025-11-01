package p000X;

/* loaded from: classes8.dex */
public enum Iy3 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    TOP("TOP"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER("CENTER");

    public final String serverValue;

    Iy3(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
