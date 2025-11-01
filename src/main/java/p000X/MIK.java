package p000X;

/* loaded from: classes9.dex */
public enum MIK {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    PLAY_NOW("PLAY_NOW"),
    /* JADX INFO: Fake field, exist only in values array */
    TAKE_THE_TOUR("TAKE_THE_TOUR"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEW_NOW("VIEW_NOW");

    public final String serverValue;

    MIK(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
