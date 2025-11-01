package p000X;

/* renamed from: X.68a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC1294968a {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    NONE("NONE"),
    VOD_VIDEO("VOD_VIDEO"),
    LIVE_VIDEO("LIVE_VIDEO"),
    SHORTS_VIDEO("SHORTS_VIDEO");

    public final String serverValue;

    EnumC1294968a(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
