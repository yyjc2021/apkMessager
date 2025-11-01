package p000X;

/* renamed from: X.Ixg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39959Ixg {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIMARY_ON_MEDIA("PRIMARY_ON_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    SECONDARY_ON_COLOR("SECONDARY_ON_COLOR"),
    /* JADX INFO: Fake field, exist only in values array */
    TRANSPARENT("TRANSPARENT");

    public final String serverValue;

    EnumC39959Ixg(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
