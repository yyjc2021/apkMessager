package p000X;

/* renamed from: X.CMh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25987CMh {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LONG("LONG"),
    MEDIUM("MEDIUM"),
    /* JADX INFO: Fake field, exist only in values array */
    SHORT("SHORT");

    public final String serverValue;

    EnumC25987CMh(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
