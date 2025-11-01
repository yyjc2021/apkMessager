package p000X;

/* renamed from: X.FLr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32474FLr {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ARRIVED("ARRIVED"),
    /* JADX INFO: Fake field, exist only in values array */
    CANCELED("CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED("EXPIRED");

    public final String serverValue;

    EnumC32474FLr(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
