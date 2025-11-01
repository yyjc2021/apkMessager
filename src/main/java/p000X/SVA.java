package p000X;

/* loaded from: classes11.dex */
public enum SVA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIDDEN("HIDDEN"),
    /* JADX INFO: Fake field, exist only in values array */
    LEFT_REACTIONS("LEFT_REACTIONS");

    public final String serverValue;

    SVA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
