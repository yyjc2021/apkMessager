package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FeE */
/* loaded from: classes7.dex */
public final class C32894FeE {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00(FbUserSession fbUserSession, Sticker sticker) {
        long jA00;
        FetchStickerPacksResult fetchStickerPacksResult;
        Optional optional;
        ImmutableList immutableList;
        StickerPack stickerPack;
        C24750yX.A0G(fbUserSession, 0);
        if (sticker.A0A == EnumC143496nE.AVATAR || C5x9.A01(sticker)) {
            return String.valueOf(sticker.hashCode());
        }
        Object objA09 = ((C143316mv) C273418w.A0D(this.A02)).A02(fbUserSession, new C1NL(AbstractC071909t.A00(AbstractC93754aD.A1b(AbstractC93724aA.A00(345), new FetchStickerPacksByIdParams(C24750yX.A07(sticker.A0F)))), fbUserSession, AbstractC93724aA.A00(41))).A09();
        if (!(objA09 instanceof FetchStickerPacksResult) || (fetchStickerPacksResult = (FetchStickerPacksResult) objA09) == null || (optional = fetchStickerPacksResult.A01) == null || (immutableList = (ImmutableList) optional.get()) == null || (stickerPack = (StickerPack) AbstractC12100Xa.A0V(immutableList)) == null) {
            jA00 = C273418w.A00(this.A01);
        } else {
            jA00 = stickerPack.A01;
            Long lValueOf = Long.valueOf(jA00);
            if (jA00 <= 0 || lValueOf == null) {
            }
        }
        return String.valueOf(jA00);
    }
}
