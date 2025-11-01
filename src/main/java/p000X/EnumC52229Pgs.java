package p000X;

/* renamed from: X.Pgs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52229Pgs {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    PHOTO("PHOTO"),
    /* JADX INFO: Fake field, exist only in values array */
    PHOTO_ADD("PHOTO_ADD"),
    /* JADX INFO: Fake field, exist only in values array */
    PLUS("PLUS");

    public final String serverValue;

    EnumC52229Pgs(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
