package p000X;

/* loaded from: classes11.dex */
public enum SWE {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BACKDATED("BACKDATED"),
    /* JADX INFO: Fake field, exist only in values array */
    CREATED("CREATED"),
    /* JADX INFO: Fake field, exist only in values array */
    DELEGATE("DELEGATE"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE");

    public final String serverValue;

    SWE(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
