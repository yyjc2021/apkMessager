package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersParams;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersResult;
import com.google.common.base.Throwables;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* renamed from: X.NlM */
/* loaded from: classes9.dex */
public final class C49286NlM implements InterfaceC162087iA, CallerContextable {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final CallerContext A06 = CallerContext.A09(C106664zg.class, "sticker_background_fetch");
    public static final String __redex_internal_original_name = "StickersAssetsDownloadConditionalWorker";
    public final C273418w A00 = C273318u.A00(65947);
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03 = C273518x.A00(69415);

    static {
        C28051Cd c28051Cd = AbstractC106674zi.A00;
        A05 = C18O.A0K(c28051Cd, "last_partial_download_time");
        A04 = C18O.A0K(c28051Cd, "download_complete_time");
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (c51k.A01()) {
            C0M4 c0m4 = this.A02.A00;
            C48c c48cA0U = C18P.A0U(c0m4);
            C28051Cd c28051Cd = A04;
            c48cA0U.Co4(c28051Cd);
            C28051Cd c28051Cd2 = A05;
            C0M4 c0m42 = this.A01.A00;
            C18P.A13(c0m42, c48cA0U, c28051Cd2);
            EnumC142416lP enumC142416lP = EnumC142416lP.A03;
            EnumC28211Dd enumC28211Dd = EnumC28211Dd.A02;
            FetchStickerPacksAndStickersParams fetchStickerPacksAndStickersParams = new FetchStickerPacksAndStickersParams();
            fetchStickerPacksAndStickersParams.A01 = enumC142416lP;
            fetchStickerPacksAndStickersParams.A00 = enumC28211Dd;
            Bundle bundleA07 = ECG.A07();
            bundleA07.putParcelable(AbstractC93724aA.A00(1166), fetchStickerPacksAndStickersParams);
            try {
                C0M4 c0m43 = this.A00.A00;
                OperationResult operationResult = (OperationResult) C1ER.A00(((BlueServiceOperationFactory) c0m43.get()).newInstance(AbstractC93724aA.A00(81), bundleA07, 1, c51k.A00()), true).get();
                if (operationResult == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (operationResult.success) {
                    FetchStickerPacksAndStickersResult fetchStickerPacksAndStickersResult = (FetchStickerPacksAndStickersResult) operationResult.A09();
                    C4GG c4ggA0e = C18N.A0e(fetchStickerPacksAndStickersResult.A00);
                    while (true) {
                        if (!c4ggA0e.hasNext()) {
                            C48c c48cA0U2 = C18P.A0U(c0m4);
                            c48cA0U2.Co4(c28051Cd2);
                            C18P.A13(c0m42, c48cA0U2, c28051Cd);
                            break;
                        }
                        StickerPack stickerPack = (StickerPack) c4ggA0e.next();
                        AbstractCollection abstractCollection = (AbstractCollection) fetchStickerPacksAndStickersResult.A01.get(stickerPack.A0B);
                        if (abstractCollection == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!(abstractCollection instanceof Collection) || !abstractCollection.isEmpty()) {
                            Iterator it = abstractCollection.iterator();
                            while (it.hasNext()) {
                                Sticker sticker = (Sticker) it.next();
                                C24750yX.A0F(sticker);
                                C0M4 c0m44 = this.A03.A00;
                                C206329qY c206329qY = (C206329qY) c0m44.get();
                                C24750yX.A0G(sticker, 0);
                                if (c206329qY.A00.A09(sticker) == null) {
                                    C139276fd c139276fd = ((C206329qY) c0m44.get()).A00;
                                    if (((c139276fd.A08(sticker) == null || c139276fd.A07(sticker) != null) ? TriState.NO : TriState.YES) != TriState.NO) {
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putParcelable("stickerPack", stickerPack);
                                        OperationResult operationResult2 = (OperationResult) C1ER.A00(C1EO.A00(bundleA0G, c51k.A00(), A06, (BlueServiceOperationFactory) c0m43.get(), AbstractC93724aA.A00(37), -11440916), true).get();
                                        if (operationResult2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (!operationResult2.success) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
            } catch (InterruptedException | ExecutionException e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return false;
    }
}
