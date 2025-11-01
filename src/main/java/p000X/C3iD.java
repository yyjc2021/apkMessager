package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.3iD */
/* loaded from: classes3.dex */
public final class C3iD implements InterfaceC76493fQ, InterfaceC76143eZ {
    public InterfaceC93684a5 A00;
    public InterfaceC93674a4 A01;
    public InterfaceC93674a4 A02;
    public final InterfaceC90234Iy A03;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07 = new C271818c(16703);
    public final C0M4 A04 = new C271818c(98397);

    public C3iD() {
        this.A06 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16986);
        this.A05 = new C271818c(16494);
        EnumC77213iE enumC77213iE = EnumC77213iE.A01;
        this.A01 = enumC77213iE;
        this.A02 = enumC77213iE;
        this.A00 = EnumC77223iF.A01;
        if (FbInjector.A02 == null) {
            FbInjector.A00();
        }
        this.A03 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
    }

    private synchronized void A00() {
        AbstractC272018e.A05(114732);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.google.common.util.concurrent.ListenableFuture] */
    public static void A01(FbUserSession fbUserSession, C3iD c3iD, Integer num) {
        SettableFuture settableFuture;
        if (((AbstractC90794Lp) c3iD.A04.get()).A0U()) {
            C0M4 c0m4 = c3iD.A05;
            C18N.A0V(c0m4).markerStart(238958771);
            C18N.A0V(c0m4).markerAnnotate(238958771, "fetch_trigger", num.intValue() != 0 ? "ON_STATE_CHANGE" : "ON_INITIALIZE");
            C41791sH c41791sH = (C41791sH) c3iD.A07.get();
            final C5H9 c5h9 = (C5H9) c41791sH.A01.get();
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310632781054924L);
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c5h9.A08.get();
            if (zAc4) {
                quickPerformanceLogger.markerAnnotate(238958771, "cachePolicy", "FULLY_CACHED");
                final SettableFuture settableFuture2 = new SettableFuture();
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                graphQlQueryParamSet.A01(((C84883x4) c5h9.A07.get()).A00(), "nt_context");
                graphQlQueryParamSet.A06("locale", ((C1D8) c5h9.A02.get()).A00().toString());
                C84783ws c84783ws = new C84783ws(C4Q1.class, null, "ZeroRatingUIQuery", null, "fbandroid", null, 2070086565, 0, 973364460L, 973364460L, false, true);
                c84783ws.A00 = graphQlQueryParamSet;
                C1F6 c1f6 = new C1F6();
                c1f6.A08(-338181066);
                c1f6.A08(1735518709);
                c1f6.A08(109250890);
                c1f6.build();
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                C24750yX.A0F(c84793wtA00);
                c84793wtA00.A08 = EnumC84823wx.A05;
                long jAxI = mobileConfigUnsafeContext.AxI(36600285369013572L);
                c84793wtA00.A04 = Long.MAX_VALUE;
                ((AbstractC91064Mx) c84793wtA00).A03 = jAxI * 1000;
                ((C95214d3) c5h9.A06.get()).A08(fbUserSession, new InterfaceC50456OTm() { // from class: X.4WP
                    @Override // p000X.InterfaceC50456OTm
                    public final void BUl(Throwable th) {
                        C5H9 c5h92 = c5h9;
                        SettableFuture settableFuture3 = settableFuture2;
                        C18N.A0V(c5h92.A08).markerEnd(238958771, (short) 3);
                        C18N.A0I(c5h92.A09).DBK(AbstractC93724aA.A00(112), AbstractC10760Rg.A0Z("Error fetching ZeroRatingUI with cache policy: ", "FULLY_CACHED"), th, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        settableFuture3.setException(th);
                    }
                }, new C58924Tf6(c5h9, settableFuture2, 1), c84793wtA00);
                settableFuture = settableFuture2;
            } else {
                quickPerformanceLogger.markerEnd(238958771, (short) 4);
                settableFuture = C1FJ.A01;
            }
            C1E6.A0E(new C4NI(c41791sH, 3), settableFuture, (Executor) c41791sH.A00.get());
        }
    }

    public static void A02(String str) {
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325660863519405L);
        C42431th.A00(AbstractC187008qz.A00(), ImmutableList.m410of(), ImmutableList.m410of(), str, "ZR_API", false, zAc4);
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean BVX() {
        A00();
        C1BN.A0B();
        this.A06.get();
        A02("isAutoFlexNewResOptinEnabled");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7d() {
        A00();
        C1BN.A0B();
        this.A06.get();
        A02("shouldEnableCarrierSignal");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7e() {
        C1BN.A06(C18Q.A09());
        if (C18N.A1X(C1CO.A03(), 72341998183391361L)) {
            return true;
        }
        A00();
        this.A06.get();
        A02("shouldEnableTimeoutDetection");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D7g(FbUserSession fbUserSession) {
        A00();
        this.A06.get();
        A02("shouldEnableZeroBalanceDetection");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8a() {
        A00();
        C1BN.A0B();
        this.A06.get();
        A02("shouldShowAutoFlexBanner");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8b(FbUserSession fbUserSession) {
        A00();
        this.A06.get();
        A02("shouldShowAutoFlexNewResExpirationDialog");
        return false;
    }

    @Override // p000X.InterfaceC76493fQ
    public boolean D8s() {
        A00();
        C1BN.A0B();
        this.A06.get();
        A02("shouldSkipUpsellInterstitialOnFreemiumFUP");
        return false;
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        A01(C1BN.A08(AbstractC76803hP.A0G(context)), this, C0RG.A01);
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
