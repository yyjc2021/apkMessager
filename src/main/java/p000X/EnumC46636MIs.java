package p000X;

/* renamed from: X.MIs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46636MIs {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    GAMING("GAMING"),
    HORIZON("HORIZON"),
    /* JADX INFO: Fake field, exist only in values array */
    REAL("REAL");

    public final String serverValue;

    EnumC46636MIs(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
