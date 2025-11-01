package p000X;

/* renamed from: X.SVm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56778SVm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_LIVE("FB_LIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    HORIZON_EVENT("HORIZON_EVENT"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSENGER_ROOM("MESSENGER_ROOM"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER("OTHER"),
    /* JADX INFO: Fake field, exist only in values array */
    THIRD_PARTY("THIRD_PARTY");

    public final String serverValue;

    EnumC56778SVm(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
