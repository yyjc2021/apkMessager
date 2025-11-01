package p000X;

/* renamed from: X.Pgr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52228Pgr {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_CENTER("BOTTOM_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_LEFT("BOTTOM_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_RIGHT("BOTTOM_RIGHT"),
    CENTER_CENTER("CENTER_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER_LEFT("CENTER_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    CENTER_RIGHT("CENTER_RIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_CENTER("TOP_CENTER"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEFT("TOP_LEFT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_RIGHT("TOP_RIGHT");

    public final String serverValue;

    EnumC52228Pgr(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
