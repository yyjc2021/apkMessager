package p000X;

/* renamed from: X.IyA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39985IyA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    POPULAR("POPULAR"),
    /* JADX INFO: Fake field, exist only in values array */
    SEARCH("SEARCH");

    public final String serverValue;

    EnumC39985IyA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
