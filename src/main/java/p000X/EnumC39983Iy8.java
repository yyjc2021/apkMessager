package p000X;

/* renamed from: X.Iy8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39983Iy8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    ERROR("ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    UPLOAD_SUCCESS("UPLOAD_SUCCESS");

    public final String serverValue;

    EnumC39983Iy8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
