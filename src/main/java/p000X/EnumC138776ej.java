package p000X;

/* renamed from: X.6ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC138776ej {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    GRID("GRID"),
    HSCROLL("HSCROLL"),
    PORTRAIT("PORTRAIT"),
    SINGLE("SINGLE"),
    VSTACK("VSTACK"),
    /* JADX INFO: Fake field, exist only in values array */
    SHARED_STACK("SHARED_STACK");

    public final String serverValue;

    EnumC138776ej(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
