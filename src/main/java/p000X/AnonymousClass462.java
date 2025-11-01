package p000X;

/* renamed from: X.462, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class AnonymousClass462 {
    public static final C5Yc A00(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                return C5Yc.PHOTO;
            }
            if (iIntValue == 3) {
                return C5Yc.ANIMATED_IMAGE;
            }
            if (iIntValue == 5) {
                return C5Yc.AUDIO;
            }
            if (iIntValue == 1) {
                return C5Yc.STICKER;
            }
            if (iIntValue == 4) {
                return C5Yc.VIDEO;
            }
        }
        return C5Yc.NONE;
    }
}
