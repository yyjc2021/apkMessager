package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AUu */
/* loaded from: classes5.dex */
public final class RunnableC21648AUu implements Runnable {
    public static final String __redex_internal_original_name = "MarketplaceMessagingLogger$logBannerCTAImpressionFromCTAId$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ A21 A01;
    public final /* synthetic */ Long A02;
    public final /* synthetic */ Long A03;

    public RunnableC21648AUu(FbUserSession fbUserSession, A21 a21, Long l, Long l2) {
        this.A00 = fbUserSession;
        this.A02 = l;
        this.A01 = a21;
        this.A03 = l2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A00;
        ((C140226hG) AbstractC29061Hl.A06(fbUserSession, 69307)).A05(new C190858yi(8, fbUserSession, this.A03, this.A01), AbstractC165637oT.A0g(), this.A02.longValue());
    }
}
