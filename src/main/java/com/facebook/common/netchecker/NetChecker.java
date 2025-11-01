package com.facebook.common.netchecker;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.C02P;
import p000X.C0Js;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0w1;
import p000X.C1BN;
import p000X.C1FJ;
import p000X.C1SM;
import p000X.C1SN;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27U;
import p000X.C28051Cd;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.C82833sn;
import p000X.EnumC82853sp;

/* loaded from: classes3.dex */
public final class NetChecker {
    public static final ListenableFuture A0E;
    public final C49Y A00;
    public final C82833sn A01;
    public final FbNetworkManager A02;
    public final C0Js A03;
    public final C02P A04;
    public final C1SN A05;
    public final FbSharedPreferences A06;
    public final C28051Cd A07;
    public final C28051Cd A08;
    public final C27U A09;
    public final ScheduledExecutorService A0A;
    public volatile long A0B;
    public volatile EnumC82853sp A0C;
    public volatile Future A0D;

    static {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        A0E = listenableFuture;
    }

    public NetChecker() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C82833sn c82833sn = (C82833sn) AbstractC272018e.A05(69481);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C49Y c49y = (C49Y) C28231Dh.A01(contextA00, 65619);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        C27U c27u = (C27U) C272118f.A01(16750);
        C02P c02p = (C02P) C272118f.A01(131141);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C1SN c1snA00 = C1SM.A00();
        C24750yX.A0G(scheduledExecutorService, 1);
        C24750yX.A0G(c0Js, 2);
        C24750yX.A0G(c82833sn, 3);
        C24750yX.A0G(c49y, 4);
        C24750yX.A0G(fbNetworkManager, 5);
        C24750yX.A0G(c27u, 6);
        C24750yX.A0G(c02p, 7);
        C24750yX.A0G(fbSharedPreferences, 8);
        this.A0A = scheduledExecutorService;
        this.A03 = c0Js;
        this.A01 = c82833sn;
        this.A00 = c49y;
        this.A02 = fbNetworkManager;
        this.A09 = c27u;
        this.A0C = EnumC82853sp.A04;
        this.A0D = A0E;
        this.A04 = c02p;
        this.A06 = fbSharedPreferences;
        this.A05 = c1snA00;
        C28051Cd c28051Cd = AbstractC28041Cc.A04;
        this.A07 = (C28051Cd) c28051Cd.A06("netchecker/").A06("last_not_captive_portal_network_name");
        this.A08 = (C28051Cd) c28051Cd.A06("netchecker/").A06("last_not_captive_portal_time");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.common.netchecker.NetChecker) */
    public static final synchronized void A00(EnumC82853sp enumC82853sp, NetChecker netChecker) {
        synchronized (netChecker) {
            EnumC82853sp enumC82853sp2 = netChecker.A0C;
            netChecker.A0C = enumC82853sp;
            if (netChecker.A0C != enumC82853sp2) {
                C49Y c49y = netChecker.A00;
                Intent intent = new Intent("com.facebook.common.netchecker.ACTION_NETCHECK_STATE_CHANGED");
                EnumC82853sp enumC82853sp3 = netChecker.A0C;
                if (enumC82853sp3 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                c49y.Cur(intent.putExtra("state", enumC82853sp3.name()));
            }
        }
    }

    @NeverInline
    public static final void A01(NetChecker netChecker, Integer num) {
        if (num == C0RG.A01) {
            netChecker.A0B = netChecker.A03.now();
            A00(EnumC82853sp.A03, netChecker);
            netChecker.A0D.cancel(true);
            netChecker.A0D = A0E;
        }
    }

    public final synchronized void A02() {
        FbNetworkManager fbNetworkManager;
        NetworkInfo networkInfoA0A;
        if (this.A04 == C02P.A0Q && (networkInfoA0A = (fbNetworkManager = this.A02).A0A()) != null && networkInfoA0A.getType() == 1) {
            final long jA09 = fbNetworkManager.A09();
            final FbUserSession fbUserSessionA02 = C1BN.A02();
            this.A0D = this.A0A.schedule(C0w1.A01(new Runnable() { // from class: X.5Zd
                public static final String __redex_internal_original_name = "NetChecker$netCheckAsync$1";

                @Override // java.lang.Runnable
                public void run() {
                    String strA0G;
                    NetChecker netChecker = this;
                    FbNetworkManager fbNetworkManager2 = netChecker.A02;
                    long jA092 = fbNetworkManager2.A09();
                    long j = jA09;
                    if (jA092 == j) {
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287067114475L) && netChecker.A05.A02()) {
                            netChecker.A0D = NetChecker.A0E;
                            netChecker.A0B = netChecker.A03.now();
                            NetChecker.A00(EnumC82853sp.A03, netChecker);
                            return;
                        }
                        String strA0G2 = fbNetworkManager2.A0G();
                        if (strA0G2 != null) {
                            FbSharedPreferences fbSharedPreferences = netChecker.A06;
                            if (strA0G2.equals(fbSharedPreferences.BGH(netChecker.A07)) && netChecker.A03.now() - fbSharedPreferences.AxM(netChecker.A08, 0L) < 432000000) {
                                return;
                            }
                        }
                        EnumC82853sp enumC82853spA00 = netChecker.A01.A00();
                        synchronized (netChecker) {
                            if (fbNetworkManager2.A09() == j && !Thread.interrupted()) {
                                if (enumC82853spA00 == EnumC82853sp.A03 && (strA0G = fbNetworkManager2.A0G()) != null) {
                                    long jNow = netChecker.A03.now();
                                    C48c c48cEdit = netChecker.A06.edit();
                                    c48cEdit.CkF(netChecker.A07, strA0G);
                                    c48cEdit.CkB(netChecker.A08, jNow);
                                    c48cEdit.commit();
                                }
                                netChecker.A0D = NetChecker.A0E;
                                netChecker.A0B = netChecker.A03.now();
                                NetChecker.A00(enumC82853spA00, netChecker);
                            }
                        }
                    }
                }
            }, "NetChecker", 0), 10000L, TimeUnit.MILLISECONDS);
        }
    }

    public final synchronized void A03() {
        this.A0D.cancel(true);
        this.A0D = A0E;
        this.A0B = 0L;
        A00(EnumC82853sp.A04, this);
    }
}
