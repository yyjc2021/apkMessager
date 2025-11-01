package p000X;

/* loaded from: classes6.dex */
public enum CMJ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    TRENDING("TRENDING"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEW_POST("VIEW_POST");

    public final String serverValue;

    CMJ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
