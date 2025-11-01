package p000X;

/* renamed from: X.SVr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56783SVr {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BRANDED_CONTENT("BRANDED_CONTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    FAN_FUNDING("FAN_FUNDING"),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURED("FEATURED"),
    /* JADX INFO: Fake field, exist only in values array */
    LIVE("LIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    POPULAR("POPULAR");

    public final String serverValue;

    EnumC56783SVr(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
