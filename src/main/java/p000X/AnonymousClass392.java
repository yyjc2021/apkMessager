package p000X;

/* renamed from: X.392, reason: invalid class name */
/* loaded from: classes2.dex */
public enum AnonymousClass392 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    UNSPECIFIED("UNSPECIFIED"),
    QUICK_EMOJI("QUICK_EMOJI"),
    AVATAR("AVATAR"),
    SUGGESTED_REPLY("SUGGESTED_REPLY"),
    POST_LWR_SUGGESTED_REPLY("POST_LWR_SUGGESTED_REPLY"),
    WRITE_WITH_AI("WRITE_WITH_AI"),
    GIF_LIGHT_WEIGHT("GIF_LIGHT_WEIGHT"),
    STICKER_LIGHT_WEIGHT("STICKER_LIGHT_WEIGHT"),
    QUICK_EMOJI_PALETTE("QUICK_EMOJI_PALETTE"),
    SUGGESTED_TEXT("SUGGESTED_TEXT"),
    SUGGESTED_EMOJI("SUGGESTED_EMOJI"),
    /* JADX INFO: Fake field, exist only in values array */
    SUGGESTED_EMOJI_TEXT("SUGGESTED_EMOJI_TEXT");

    public final String serverValue;

    AnonymousClass392(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
