package p000X;

/* renamed from: X.FMi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32490FMi {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CM("CM"),
    DISCOVERABLE_CHANNEL("DISCOVERABLE_CHANNEL"),
    /* JADX INFO: Fake field, exist only in values array */
    E2EE_GROUP("E2EE_GROUP"),
    /* JADX INFO: Fake field, exist only in values array */
    E2EE_P2P("E2EE_P2P"),
    P2P("P2P");

    public final String serverValue;

    EnumC32490FMi(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
