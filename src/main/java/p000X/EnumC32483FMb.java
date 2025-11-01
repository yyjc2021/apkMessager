package p000X;

/* renamed from: X.FMb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32483FMb {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    MISSED("MISSED"),
    ENDED("ENDED"),
    /* JADX INFO: Fake field, exist only in values array */
    STARTED("STARTED");

    public final String serverValue;

    EnumC32483FMb(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
