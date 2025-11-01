package p000X;

/* loaded from: classes11.dex */
public enum SW2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY("LEGACY"),
    /* JADX INFO: Fake field, exist only in values array */
    LOCKED("LOCKED"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN("OPEN");

    public final String serverValue;

    SW2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
