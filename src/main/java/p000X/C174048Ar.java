package p000X;

import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Ar */
/* loaded from: classes5.dex */
public final class C174048Ar {
    public static final C5x9 A00 = new C5x9();

    public static final boolean A00(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        if (sticker.A0A != EnumC143496nE.AVATAR) {
            return false;
        }
        String strA00 = sticker.A00();
        return (strA00 == null || strA00.length() == 0) && !sticker.A0H;
    }

    @NeverInline
    public static final boolean A01(Sticker sticker) {
        AvatarStickerMetadata avatarStickerMetadata;
        C24750yX.A0G(sticker, 0);
        return sticker.A0A == EnumC143496nE.AVATAR && (avatarStickerMetadata = sticker.A0B) != null && avatarStickerMetadata.A00 > 1;
    }
}
