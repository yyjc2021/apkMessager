package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;

/* loaded from: classes7.dex */
public final class EZ0 extends AbstractC45222La6 {
    public final /* synthetic */ C7PZ A00;
    public final /* synthetic */ C147746uk A01;
    public final /* synthetic */ SettableFuture A02;

    public EZ0(C7PZ c7pz, C147746uk c147746uk, SettableFuture settableFuture) {
        this.A01 = c147746uk;
        this.A00 = c7pz;
        this.A02 = settableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        Object m1t;
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0G(operationResult, 0);
        C147746uk c147746uk = this.A01;
        c147746uk.A00 = null;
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
        this.A02.set(m1t);
        C4G2 c4g2 = c147746uk.A01;
        if (c4g2 != null) {
            c4g2.CCl(this.A00, m1t);
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        C147746uk c147746uk = this.A01;
        C7PZ c7pz = this.A00;
        SettableFuture settableFuture = this.A02;
        C18960nH.A05(C147746uk.class, "fetchStickerPacksAsync failed", serviceException);
        settableFuture.setException(serviceException);
        C4G2 c4g2 = c147746uk.A01;
        if (c4g2 != null) {
            c4g2.CCM(c7pz, serviceException);
        }
    }
}
