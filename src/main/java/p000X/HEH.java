package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HEH implements Runnable {
    public static final String __redex_internal_original_name = "RealTimeRankingRequestHandler$issueRealTimeRankingRequest$realTimeRankingTimeoutRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34053G2c A01;
    public final /* synthetic */ GKX A02;

    public HEH(FbUserSession fbUserSession, C34053G2c c34053G2c, GKX gkx) {
        this.A02 = gkx;
        this.A00 = fbUserSession;
        this.A01 = c34053G2c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GKX gkx = this.A02;
        InterfaceC76223ei interfaceC76223ei = gkx.A01;
        if (interfaceC76223ei != null) {
            ((C23K) AbstractC29061Hl.A06(this.A00, 66145)).A01(interfaceC76223ei);
        }
        if (gkx.A0D) {
            ((GLP) C273418w.A0D(gkx.A07)).A03(GKX.A0E);
        }
        C273418w.A0G(gkx.A0C);
        FbUserSession fbUserSession = this.A00;
        if (!C18N.A1X(C1CO.A08(), 36321507630728851L)) {
            ((GLI) C273418w.A0D(gkx.A0B)).A01(fbUserSession);
        }
        C273418w.A06(gkx.A05).DBI("RealTimeRankingRequestHandler", AbstractC10760Rg.A0X("Real-time ranking SP timed out after ", gkx.A03, " ms."));
        C34053G2c c34053G2c = this.A01;
        if (c34053G2c != null) {
            C34407GPx.A00(EnumC32514FNq.FALLBACK_TO_CACHE, c34053G2c.A00.A05, c34053G2c.A01, c34053G2c.A02);
        }
    }
}
