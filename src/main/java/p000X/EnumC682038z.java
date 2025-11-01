package p000X;

/* renamed from: X.38z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC682038z {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_AND_MODS_ONLY("ADMIN_AND_MODS_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_ONLY("ADMIN_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    ANNOUNCEMENT("ANNOUNCEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    BROADCAST("BROADCAST"),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE("PRIVATE"),
    /* JADX INFO: Fake field, exist only in values array */
    PUBLIC("PUBLIC"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORTERS_ONLY("SUPPORTERS_ONLY");

    public final String serverValue;

    EnumC682038z(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
