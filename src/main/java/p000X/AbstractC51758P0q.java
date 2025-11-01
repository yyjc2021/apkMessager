package p000X;

import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;

/* renamed from: X.P0q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51758P0q extends AbstractC51759P0r {
    public final C53600QQy A00 = new C53600QQy();

    public static final int A02(InterfaceC56041Rup interfaceC56041Rup, C51286OpT c51286OpT) {
        EnumC41571rt enumC41571rt;
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = (InspirationCaptionStickerInfo) interfaceC56041Rup;
        if (inspirationCaptionStickerInfo.A05 == -16777216 && inspirationCaptionStickerInfo.A04 != 2) {
            enumC41571rt = EnumC41571rt.A07;
        } else {
            if (inspirationCaptionStickerInfo.A04 == 2) {
                return c51286OpT.A00;
            }
            enumC41571rt = EnumC41571rt.A09;
        }
        return enumC41571rt.lightModeFallBackColorInt;
    }

    public static final int A03(InterfaceC56041Rup interfaceC56041Rup, C51286OpT c51286OpT) {
        EnumC41571rt enumC41571rt;
        InspirationCaptionStickerInfo inspirationCaptionStickerInfo = (InspirationCaptionStickerInfo) interfaceC56041Rup;
        if (inspirationCaptionStickerInfo.A05 == -16777216 && inspirationCaptionStickerInfo.A04 == 2) {
            enumC41571rt = EnumC41571rt.A07;
        } else {
            if (inspirationCaptionStickerInfo.A04 != 2) {
                return c51286OpT.A00;
            }
            enumC41571rt = EnumC41571rt.A09;
        }
        return enumC41571rt.lightModeFallBackColorInt;
    }
}
