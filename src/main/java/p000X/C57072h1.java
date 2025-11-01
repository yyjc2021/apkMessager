package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionFetchRankingScoreStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.PrefetchCloseConnectionStart;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.2h1 */
/* loaded from: classes2.dex */
public final class C57072h1 {
    public static int A07 = 13;
    public C69633Gr A00;
    public List A01;
    public List A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C57072h1(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16665);
        this.A04 = C273518x.A00(68262);
        this.A06 = C273518x.A00(67818);
        C17700kr c17700kr = C17700kr.A00;
        this.A02 = c17700kr;
        this.A01 = c17700kr;
    }

    public final void A00() {
        C02M.A05("CloseConnectionsPrefetcher.prefetchCloseConnections", 1213122077);
        try {
            C0M4 c0m4 = this.A04.A00;
            A07 = (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).AxI(72624439527540354L);
            C36021h2 c36021h2 = (C36021h2) C272118f.A01(99344);
            C03G c03g = new C03G();
            FbUserSession fbUserSession = this.A03;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            c03g.element = c36021h2.A03(fbUserSession, immutableListM410of, -1);
            if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72342964550575479L)) {
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                C24750yX.A0C(immutableListM410of2);
                c03g.element = c36021h2.A04(immutableListM410of2, -1);
            }
            ((C36051h5) c03g.element).A01 = new C63762uj(this, 0);
            if (this.A02.isEmpty()) {
                ((C1RX) this.A06.A00.get()).A0I("inbox_tray/fetch_cc_start/fetch_rs_start");
                C1ON.A00().Cjl(new PrefetchCloseConnectionFetchRankingScoreStart());
                ListenableFuture listenableFutureA03 = ((C36001gz) this.A05.A00.get()).A03(A07);
                C24750yX.A0C(listenableFutureA03);
                C1E6.A0E(new C63772uk(this, c03g, 1), listenableFutureA03, (Executor) C272118f.A01(16414));
            } else {
                ((C1RX) C273418w.A0D(this.A06)).A0I("inbox_tray/fetch_cc/start");
                C1ON.A00().Cjl(new PrefetchCloseConnectionStart());
                if (C18N.A1X(C31991Xn.A00(c0m4), 72342964550575479L)) {
                    ((C36051h5) c03g.element).A0C(C18N.A0d(this.A02));
                } else {
                    ((C57082h2) C273418w.A0D(((C36051h5) c03g.element).A0K)).A00 = C18N.A0d(this.A02);
                }
                ((C36051h5) c03g.element).A0B(fbUserSession);
            }
            C02M.A00(-113469621);
        } catch (Throwable th) {
            C02M.A00(542676372);
            throw th;
        }
    }
}
