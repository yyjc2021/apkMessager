package p000X;

/* renamed from: X.Ixq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39969Ixq {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    GROUP_THREAD("GROUP_THREAD"),
    /* JADX INFO: Fake field, exist only in values array */
    ONE_TO_ONE_THREAD("ONE_TO_ONE_THREAD");

    public final String serverValue;

    EnumC39969Ixq(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
