package p000X;

/* renamed from: X.SUu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56760SUu {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOW("FOLLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    FOLLOW_AND_GET_NEW_POST_NOTIFS("FOLLOW_AND_GET_NEW_POST_NOTIFS"),
    /* JADX INFO: Fake field, exist only in values array */
    INELIGIBLE("INELIGIBLE"),
    /* JADX INFO: Fake field, exist only in values array */
    UNFOLLOW("UNFOLLOW");

    public final String serverValue;

    EnumC56760SUu(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
