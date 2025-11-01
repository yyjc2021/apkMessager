package p000X;

/* loaded from: classes8.dex */
public enum Iy5 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LEFT("LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER("CENTER");

    public final String serverValue;

    Iy5(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
