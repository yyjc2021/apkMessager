package p000X;

/* renamed from: X.IyM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39997IyM {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    REASONING("REASONING"),
    TEXT("TEXT"),
    /* JADX INFO: Fake field, exist only in values array */
    VOICE("VOICE");

    public final String serverValue;

    EnumC39997IyM(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
