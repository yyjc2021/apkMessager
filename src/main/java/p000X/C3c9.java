package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.ratings.MarketplaceRatingsMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.responsiveness.MarketplaceBuyerResponsivenessMetadata;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.3c9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3c9 extends C0RQ implements Function0 {
    public static final C3c9 A00 = new C3c9();

    public C3c9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return new AnonymousClass499() { // from class: X.3UX
            public final AnonymousClass289 A00 = BWJ.A03;

            @Override // p000X.AnonymousClass499
            public AnonymousClass289 Auy() {
                return this.A00;
            }

            @Override // p000X.AnonymousClass499
            public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                Double dValueOf;
                Integer numValueOf;
                C24750yX.A0G(threadSummary, 0);
                if (!ThreadKey.A0o(threadSummary.A0i)) {
                    return null;
                }
                HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                MarketplaceRatingsMetadata marketplaceRatingsMetadata = (MarketplaceRatingsMetadata) heterogeneousMapB06.A00(MarketplaceRatingsMetadata.A02);
                MarketplaceBuyerResponsivenessMetadata marketplaceBuyerResponsivenessMetadata = (MarketplaceBuyerResponsivenessMetadata) heterogeneousMapB06.A00(MarketplaceBuyerResponsivenessMetadata.A02);
                if (marketplaceRatingsMetadata != null) {
                    dValueOf = Double.valueOf(marketplaceRatingsMetadata.A00);
                    numValueOf = Integer.valueOf(marketplaceRatingsMetadata.A01);
                } else {
                    dValueOf = null;
                    numValueOf = null;
                }
                Double dValueOf2 = marketplaceBuyerResponsivenessMetadata != null ? Double.valueOf(marketplaceBuyerResponsivenessMetadata.A00) : null;
                BWJ bwj = new BWJ();
                bwj.A01 = dValueOf;
                bwj.A02 = numValueOf;
                bwj.A00 = dValueOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bwj;
            }
        };
    }
}
