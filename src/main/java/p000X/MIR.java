package p000X;

/* loaded from: classes9.dex */
public enum MIR {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BUFFER("BUFFER"),
    /* JADX INFO: Fake field, exist only in values array */
    IGNORE("IGNORE"),
    /* JADX INFO: Fake field, exist only in values array */
    REPORT("REPORT");

    public final String serverValue;

    MIR(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
