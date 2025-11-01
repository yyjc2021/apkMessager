package com.facebook.common.netchecker;

import android.net.NetworkInfo;
import com.facebook.common.netchecker.AndroidNetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC93734aB;
import p000X.C02P;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1FJ;
import p000X.C1SM;
import p000X.C1SN;
import p000X.C1Uu;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.C61642qt;
import p000X.EnumC82853sp;
import p000X.InterfaceC88434Ac;

/* loaded from: classes4.dex */
public final class AndroidNetChecker {
    public static final ListenableFuture A09;
    public InterfaceC88434Ac A00;
    public final C49Y A01;
    public final FbNetworkManager A02;
    public final C1Uu A03;
    public final C02P A04;
    public final C1SN A05;
    public final ScheduledExecutorService A06;
    public volatile EnumC82853sp A07;
    public volatile Future A08;

    static {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        A09 = listenableFuture;
    }

    public AndroidNetChecker() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
        C49Y c49y = (C49Y) C28231Dh.A01(C18N.A0D(), 65619);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        C02P c02p = (C02P) AbstractC93734aB.A11();
        C1SN c1snA00 = C1SM.A00();
        C1Uu c1UuA00 = C1Uu.A06.A00(C18N.A0D());
        C18Q.A0J(1, scheduledExecutorService, c49y, fbNetworkManager, c02p);
        this.A06 = scheduledExecutorService;
        this.A01 = c49y;
        this.A02 = fbNetworkManager;
        this.A04 = c02p;
        this.A05 = c1snA00;
        this.A03 = c1UuA00;
        this.A07 = EnumC82853sp.A04;
        this.A08 = A09;
        this.A00 = new InterfaceC88434Ac() { // from class: X.4w6
            @Override // p000X.InterfaceC88434Ac
            public final void CH6(C61642qt c61642qt) {
                C24750yX.A0G(c61642qt, 0);
                final AndroidNetChecker androidNetChecker = this.A00;
                EnumC82853sp enumC82853spA00 = AndroidNetChecker.A00(c61642qt);
                EnumC82853sp enumC82853sp = androidNetChecker.A07;
                EnumC82853sp enumC82853sp2 = EnumC82853sp.A02;
                if ((enumC82853sp == enumC82853sp2 && enumC82853spA00 == EnumC82853sp.A03) || (androidNetChecker.A07 == EnumC82853sp.A03 && enumC82853spA00 == enumC82853sp2)) {
                    synchronized (androidNetChecker) {
                        if (androidNetChecker.A04 == C02P.A0Q) {
                            androidNetChecker.A07 = EnumC82853sp.A04;
                            Future future = androidNetChecker.A08;
                            ListenableFuture listenableFuture = AndroidNetChecker.A09;
                            if (future != listenableFuture) {
                                androidNetChecker.A08.cancel(false);
                                androidNetChecker.A08 = listenableFuture;
                            }
                            final long jA09 = androidNetChecker.A02.A09();
                            androidNetChecker.A08 = androidNetChecker.A06.schedule(C0w1.A01(new Runnable() { // from class: X.3XZ
                                public static final String __redex_internal_original_name = "AndroidNetChecker$netCheckAsync$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    AndroidNetChecker androidNetChecker2 = androidNetChecker;
                                    FbNetworkManager fbNetworkManager2 = androidNetChecker2.A02;
                                    if (fbNetworkManager2.A09() == jA09) {
                                        NetworkInfo networkInfoA0A = fbNetworkManager2.A0A();
                                        EnumC82853sp enumC82853spA002 = (networkInfoA0A == null || networkInfoA0A.getType() != 1 || androidNetChecker2.A05.A02()) ? EnumC82853sp.A03 : AndroidNetChecker.A00(androidNetChecker2.A03.A04);
                                        synchronized (androidNetChecker2) {
                                            EnumC82853sp enumC82853sp3 = androidNetChecker2.A07;
                                            androidNetChecker2.A07 = enumC82853spA002;
                                            if (androidNetChecker2.A07 != enumC82853sp3) {
                                                androidNetChecker2.A01.Cur(AnonymousClass001.A08("com.facebook.common.netchecker.ACTION_ANDROID_NETCHECKER_STATE_CHANGED").putExtra("state", androidNetChecker2.A07.name()));
                                            }
                                        }
                                    }
                                }
                            }, "AndroidNetChecker", 0), 10000L, TimeUnit.MILLISECONDS);
                        }
                    }
                }
            }
        };
    }

    public static final EnumC82853sp A00(C61642qt c61642qt) {
        Object obj;
        Object obj2 = c61642qt.A02;
        if (obj2 == null) {
            return EnumC82853sp.A04;
        }
        Boolean boolA0g = C18N.A0g();
        return (obj2.equals(boolA0g) || !((obj = c61642qt.A04) == null || obj.equals(boolA0g))) ? EnumC82853sp.A03 : EnumC82853sp.A02;
    }

    @NeverInline
    public final EnumC82853sp A01() {
        NetworkInfo networkInfoA0A;
        return (this.A05.A02() || (networkInfoA0A = this.A02.A0A()) == null || networkInfoA0A.getType() != 1) ? EnumC82853sp.A03 : A00(this.A03.A04);
    }
}
