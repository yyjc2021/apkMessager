package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.9w8 */
/* loaded from: classes5.dex */
public final class C208819w8 {
    public final C273418w A00 = C273318u.A00(69267);

    public final long A00(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        String strA00 = ((C208809w7) C273418w.A0D(this.A00)).A00(sticker);
        if (strA00 == null) {
            return -1L;
        }
        switch (strA00.hashCode()) {
            case -1446666299:
                return strA00.equals("keyframes") ? 2L : -1L;
            case -1096937569:
                return strA00.equals("lottie") ? 3L : -1L;
            case 111145:
                return strA00.equals("png") ? 0L : -1L;
            case 3645340:
                return strA00.equals("webp") ? 1L : -1L;
            default:
                return -1L;
        }
    }
}
