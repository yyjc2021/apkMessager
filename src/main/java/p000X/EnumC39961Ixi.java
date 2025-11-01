package p000X;

/* renamed from: X.Ixi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39961Ixi {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    MICRO("MICRO"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIMARY("PRIMARY"),
    /* JADX INFO: Fake field, exist only in values array */
    SECONDARY("SECONDARY"),
    /* JADX INFO: Fake field, exist only in values array */
    SMALL("SMALL");

    public final String serverValue;

    EnumC39961Ixi(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
