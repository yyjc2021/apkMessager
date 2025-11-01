package p000X;

/* loaded from: classes6.dex */
public enum CMA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EMOJI("EMOJI"),
    /* JADX INFO: Fake field, exist only in values array */
    MUSIC("MUSIC"),
    /* JADX INFO: Fake field, exist only in values array */
    TAG("TAG"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT("TEXT");

    public final String serverValue;

    CMA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
