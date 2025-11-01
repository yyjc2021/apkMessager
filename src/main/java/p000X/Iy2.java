package p000X;

/* loaded from: classes8.dex */
public enum Iy2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    START("START"),
    /* JADX INFO: Fake field, exist only in values array */
    END("END");

    public final String serverValue;

    Iy2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
