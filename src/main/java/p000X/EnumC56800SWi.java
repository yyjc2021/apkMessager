package p000X;

/* renamed from: X.SWi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56800SWi {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADD_AND_REMOVE("ADD_AND_REMOVE"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    REMOVE_ONLY("REMOVE_ONLY");

    public final String serverValue;

    EnumC56800SWi(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
