package p000X;

/* renamed from: X.FLx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32479FLx {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CLIENT_RULESET_OUTDATED("CLIENT_RULESET_OUTDATED"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_NO_DATA("SERVER_NO_DATA"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_NO_RULESET("SERVER_NO_RULESET");

    public final String serverValue;

    EnumC32479FLx(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
