package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lp8 */
/* loaded from: classes9.dex */
public abstract class AbstractC46059Lp8 extends AbstractC878046y {
    public static final CutoutStickerODMLService A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        CutoutStickerODMLService cutoutStickerODMLService = new CutoutStickerODMLService();
        cutoutStickerODMLService.A00 = fbUserSessionA0A;
        cutoutStickerODMLService.A03 = C273518x.A00(131927);
        cutoutStickerODMLService.A02 = C273518x.A00(131872);
        cutoutStickerODMLService.A01 = C18N.A0L();
        cutoutStickerODMLService.A05 = AbstractC93744aC.A10();
        cutoutStickerODMLService.A04 = (C27364CtT) C1C7.A05(fbUserSessionA0A, 82876);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cutoutStickerODMLService;
    }
}
