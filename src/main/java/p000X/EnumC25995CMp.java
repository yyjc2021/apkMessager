package p000X;

/* renamed from: X.CMp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25995CMp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    IN_REVIEW("IN_REVIEW"),
    REJECTED("REJECTED"),
    SAFETY_WARNING("SAFETY_WARNING"),
    TAKEN_DOWN("TAKEN_DOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    TURN_LIMITED("TURN_LIMITED");

    public final String serverValue;

    EnumC25995CMp(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
