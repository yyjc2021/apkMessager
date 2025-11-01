package p000X;

/* loaded from: classes9.dex */
public enum MIT {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH_FRICTION_UPSELL("HIGH_FRICTION_UPSELL"),
    /* JADX INFO: Fake field, exist only in values array */
    NOTICE_1("NOTICE_1"),
    /* JADX INFO: Fake field, exist only in values array */
    NOTICE_2("NOTICE_2");

    public final String serverValue;

    MIT(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
