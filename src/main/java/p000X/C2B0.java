package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.classpreload.MsysThreadViewClassPreloader;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2B0 */
/* loaded from: classes2.dex */
public final class C2B0 {
    public Integer A00;
    public final C273418w A02;
    public final Integer A05;
    public final C273418w A04 = C273318u.A00(67332);
    public final C273418w A01 = C273318u.A00(67331);
    public final C273418w A03 = C273518x.A00(67330);

    public C2B0() {
        Integer num = C0RG.A00;
        this.A00 = num;
        this.A05 = num;
        this.A02 = C273518x.A00(67028);
    }

    public static final void A00(C2B0 c2b0) {
        int i;
        c2b0.A03.A00.get();
        C02M.A05("ThreadNavigationClassPreloadManager.preloadMsysThreadView", -154562228);
        try {
            try {
                c2b0.A00 = C0RG.A01;
                ((MsysThreadViewClassPreloader) c2b0.A04.A00.get()).A01();
                c2b0.A00 = C0RG.A0C;
                i = -41618310;
            } catch (Throwable unused) {
                C18960nH.A0E("ThreadNavigationClassPreloadManager", "Error running MsysThreadViewClassPreloader");
                c2b0.A00 = C0RG.A0N;
                i = -1915329691;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-92514737);
            throw th;
        }
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A03.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323195552288772L)) {
            A00(this);
            return;
        }
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        C1IT c1it = (C1IT) this.A02.A00.get();
        c1i7.A03("MsysThreadViewClassPreloader");
        c1i7.A02("Background");
        c1i7.A01 = new Runnable() { // from class: X.2B2
            public static final String __redex_internal_original_name = "ThreadNavigationClassPreloadManager$prepareMsysThreadViewNavigation$1";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C2B0 A01;

            public C2B2(FbUserSession fbUserSession2, C2B0 this) {
                c2b0 = this;
                fbUserSession = fbUserSession2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C2B0.A00(c2b0);
            }
        };
        c1it.A03(c1i7.A01(), "KeepExisting");
    }
}
