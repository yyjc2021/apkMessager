package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.2vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64262vd implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f268$t;
    public final Object A00;
    public final Object A01;

    public C64262vd(FbUserSession fbUserSession, C23L c23l, int i) {
        this.f268$t = i;
        this.A00 = c23l;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        C23M c23mA00;
        switch (this.f268$t) {
            case 0:
                iA00 = C0D8.A00(-1074150058);
                C472625x c472625x = (C472625x) this.A00;
                if (c472625x.A0G) {
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    EnumC472825z enumC472825z = EnumC472825z.A02;
                    C23N c23n = C23N.A05;
                    C472625x.A00(fbUserSession, c472625x, enumC472825z, c23n, null);
                    C472625x.A00(fbUserSession, c472625x, EnumC472825z.A03, c23n, null);
                } else {
                    Executor executorA14 = C18N.A14(c472625x.A09);
                    final FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    executorA14.execute(new Runnable() { // from class: X.3Xv
                        public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$1$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C23M c23m;
                            C472625x c472625x2 = (C472625x) this.A00;
                            if (((FbNetworkManager) c472625x2.A05.get()).A0R()) {
                                C1SN c1sn = c472625x2.A0A;
                                c23m = c1sn.A02() ? C23M.A02 : C23M.A06;
                                if ((c1sn.A02() ? C23M.A02 : C23M.A06) == c472625x2.A01) {
                                    return;
                                }
                            } else {
                                c23m = C23M.A05;
                            }
                            C472625x.A02(c472625x2, C23N.A05, c23m);
                        }
                    });
                }
                i = 1259011210;
                break;
            case 1:
                iA00 = C0D8.A00(1697329308);
                final C472625x c472625x2 = (C472625x) this.A00;
                boolean z = c472625x2.A0G;
                final FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                if (z) {
                    EnumC472825z enumC472825z2 = EnumC472825z.A02;
                    C23N c23n2 = C23N.A03;
                    C472625x.A00(fbUserSession3, c472625x2, enumC472825z2, c23n2, null);
                    C472625x.A00(fbUserSession3, c472625x2, EnumC472825z.A03, c23n2, null);
                } else {
                    final C23N c23n3 = C23N.A03;
                    C18N.A14(c472625x2.A09).execute(new Runnable() { // from class: X.5id
                        public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C472625x c472625x3 = c472625x2;
                            C472625x.A02(c472625x3, c23n3, c472625x3.Ag3());
                        }
                    });
                }
                i = -1023813173;
                break;
            case 2:
                iA00 = C0D8.A00(1606080345);
                final C472625x c472625x3 = (C472625x) this.A00;
                boolean z2 = c472625x3.A0G;
                final FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                if (z2) {
                    EnumC472825z enumC472825z3 = EnumC472825z.A02;
                    C23N c23n4 = C23N.A02;
                    C472625x.A00(fbUserSession4, c472625x3, enumC472825z3, c23n4, null);
                    C472625x.A00(fbUserSession4, c472625x3, EnumC472825z.A03, c23n4, null);
                } else {
                    final C23N c23n5 = C23N.A02;
                    C18N.A14(c472625x3.A09).execute(new Runnable() { // from class: X.5id
                        public static final String __redex_internal_original_name = "UnifiedBannerConnectionStatusMonitor$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C472625x c472625x32 = c472625x3;
                            C472625x.A02(c472625x32, c23n5, c472625x32.Ag3());
                        }
                    });
                }
                i = 2013429011;
                break;
            case 3:
                iA00 = C0D8.A00(791792624);
                C23L c23l = (C23L) this.A00;
                if (((FbNetworkManager) c23l.A06.get()).A0R()) {
                    c23mA00 = C23L.A00(c23l);
                    if (c23mA00 == c23l.A01) {
                        ScheduledFuture scheduledFuture = c23l.A03;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                    }
                    i = -235075918;
                    break;
                } else {
                    c23mA00 = C23M.A05;
                }
                C23L.A02(c23l, C23N.A05, c23mA00);
                i = -235075918;
            case 4:
                iA00 = C0D8.A00(-1926901577);
                C23L c23l2 = (C23L) this.A00;
                C23L.A02(c23l2, C23N.A04, C23L.A00(c23l2));
                i = -682253650;
                break;
            default:
                iA00 = C0D8.A00(-1694563407);
                C23L c23l3 = (C23L) this.A00;
                C23L.A02(c23l3, C23N.A03, C23L.A00(c23l3));
                i = -1721732384;
                break;
        }
        C0D8.A01(i, iA00);
    }

    public C64262vd(FbUserSession fbUserSession, C472625x c472625x, int i) {
        this.f268$t = i;
        this.A00 = c472625x;
        this.A01 = fbUserSession;
    }
}
