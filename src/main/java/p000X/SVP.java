package p000X;

/* loaded from: classes11.dex */
public enum SVP {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    STREAMER_HUB("STREAMER_HUB"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO_PLAYER("VIDEO_PLAYER");

    public final String serverValue;

    SVP(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
