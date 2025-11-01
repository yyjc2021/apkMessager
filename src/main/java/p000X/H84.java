package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class H84 implements InterfaceC878647k, CallerContextable {
    public static final String __redex_internal_original_name = "StickerToPackMetadataLoader$fetchStickerPackAsync$packFetchFuture$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32649FTj A01;
    public final /* synthetic */ C30454ENx A02;

    public H84(FbUserSession fbUserSession, C32649FTj c32649FTj, C30454ENx c30454ENx) {
        this.A01 = c32649FTj;
        this.A02 = c30454ENx;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        FetchStickerPacksResult fetchStickerPacksResult;
        ListenableFuture listenableFutureA09;
        C4GG c4ggA0e = C18N.A0e(((FetchStickersResult) ECH.A0B(obj).A09()).A00);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                break;
            }
            Sticker sticker = (Sticker) c4ggA0e.next();
            if (C24750yX.areEqual(sticker.A0D, this.A01.A00)) {
                if (sticker.A0H) {
                    fetchStickerPacksResult = FetchStickerPacksResult.A02;
                } else {
                    String str = sticker.A0F;
                    if (str == null || str.length() == 0) {
                        break;
                    }
                    if (sticker.A0A == EnumC143496nE.PAIR_AI_GENERATED) {
                        fetchStickerPacksResult = FetchStickerPacksResult.A04;
                    } else {
                        FetchStickerPacksByIdParams fetchStickerPacksByIdParams = new FetchStickerPacksByIdParams(AbstractC29301Ir.A03(str));
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable(AbstractC93724aA.A00(345), fetchStickerPacksByIdParams);
                        BlueServiceOperationFactory blueServiceOperationFactoryA0A = ECH.A0A(this.A02.A03);
                        listenableFutureA09 = C1ER.A00(C1EO.A00(bundleA0G, this.A00, AbstractC93744aC.A0C(this), blueServiceOperationFactoryA0A, AbstractC93724aA.A00(41), -2070592702), true);
                    }
                }
            }
        }
        fetchStickerPacksResult = new FetchStickerPacksResult(null, null);
        listenableFutureA09 = C1E6.A09(OperationResult.A01(fetchStickerPacksResult));
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }
}
