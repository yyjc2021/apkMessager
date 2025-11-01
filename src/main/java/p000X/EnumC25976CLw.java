package p000X;

/* renamed from: X.CLw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25976CLw {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EVERYONE("EVERYONE"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS("FRIENDS"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS_AND_MUTUAL_GAME_PLAYERS("FRIENDS_AND_MUTUAL_GAME_PLAYERS"),
    /* JADX INFO: Fake field, exist only in values array */
    ONLY_ME("ONLY_ME");

    public final String serverValue;

    EnumC25976CLw(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
