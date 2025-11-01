package p000X;

/* loaded from: classes9.dex */
public enum MJ3 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    PERMISSION_2_0("PERMISSION_2_0"),
    PLATFORM("PLATFORM"),
    SANDBOX_NEW_GAME_NOTICE("SANDBOX_NEW_GAME_NOTICE"),
    SANDBOX_ONBOARDING("SANDBOX_ONBOARDING");

    public final String serverValue;

    MJ3(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
