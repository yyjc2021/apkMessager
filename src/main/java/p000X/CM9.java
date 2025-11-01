package p000X;

/* loaded from: classes6.dex */
public enum CM9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EASY("EASY"),
    /* JADX INFO: Fake field, exist only in values array */
    HARD("HARD"),
    /* JADX INFO: Fake field, exist only in values array */
    MODERATE("MODERATE");

    public final String serverValue;

    CM9(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
