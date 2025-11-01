package p000X;

/* loaded from: classes6.dex */
public enum CM8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COMMUNITY_INTRO("COMMUNITY_INTRO"),
    /* JADX INFO: Fake field, exist only in values array */
    GROW_YOUR_COMMUNITY("GROW_YOUR_COMMUNITY"),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_INVITE_OTHERS("MEMBER_INVITE_OTHERS"),
    /* JADX INFO: Fake field, exist only in values array */
    UPDATE_COMMUNITY_INFO("UPDATE_COMMUNITY_INFO");

    public final String serverValue;

    CM8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
