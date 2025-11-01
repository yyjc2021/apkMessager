package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;

/* loaded from: classes7.dex */
public final class EZ3 extends AbstractC45222La6 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32649FTj A01;
    public final /* synthetic */ C30454ENx A02;
    public final /* synthetic */ SettableFuture A03;

    public EZ3(FbUserSession fbUserSession, C32649FTj c32649FTj, C30454ENx c30454ENx, SettableFuture settableFuture) {
        this.A02 = c30454ENx;
        this.A00 = fbUserSession;
        this.A01 = c32649FTj;
        this.A03 = settableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object m1t;
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0G(operationResult, 0);
        C30454ENx c30454ENx = this.A02;
        c30454ENx.A00 = null;
        FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) operationResult.A09();
        Optional optional = fetchStickerPacksResult.A01;
        if (!optional.isPresent() || ((AbstractCollection) optional.get()).isEmpty()) {
            m1t = fetchStickerPacksResult.equals(FetchStickerPacksResult.A04) ? new M1T() : new M1S();
        } else {
            StickerPack stickerPack = (StickerPack) ((ImmutableList) optional.get()).get(0);
            C24750yX.A0F(stickerPack);
            FKn fKn = (FKn) fetchStickerPacksResult.A00(stickerPack).get();
            C24750yX.A0F(fKn);
            m1t = new M1U(stickerPack, fKn);
        }
        this.A03.set(m1t);
        C4G2 c4g2 = c30454ENx.A01;
        if (c4g2 != null) {
            c4g2.CCl(this.A01, m1t);
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        C30454ENx c30454ENx = this.A02;
        C32649FTj c32649FTj = this.A01;
        SettableFuture settableFuture = this.A03;
        C18960nH.A05(C30454ENx.class, "fetchStickerPacksAsync failed", serviceException);
        settableFuture.setException(serviceException);
        C4G2 c4g2 = c30454ENx.A01;
        if (c4g2 != null) {
            c4g2.CCM(c32649FTj, serviceException);
        }
    }
}
