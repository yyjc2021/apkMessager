package p000X;

/* renamed from: X.6Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC134236Rx {
    public static final String A00(Integer num) {
        if (num == null) {
            return "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        int iIntValue = num.intValue();
        return iIntValue == 1 ? "MULTI_PHOTO" : iIntValue == 2 ? "VIDEO" : iIntValue == 3 ? "MESSENGER_ICON" : iIntValue == 4 ? "INSTAGRAM_ICON" : iIntValue == 7 ? "LIVE" : iIntValue == 8 ? "REELS_ICON" : iIntValue == 10 ? "YOUTUBE_VIDEO" : iIntValue == 11 ? AbstractC165597oP.A00(74) : iIntValue == 13 ? "BLUR" : iIntValue == 14 ? "PILL" : iIntValue == 15 ? "MESSENGER_CHANNEL_IMAGE" : iIntValue == 17 ? "DXMA_LIVE" : iIntValue == 18 ? "DXMA_LIVE_ENDED" : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
    }
}
