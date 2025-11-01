package com.facebook.location.foreground;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.inject.FbInjector;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC62122ri;
import p000X.AnonymousClass000;
import p000X.AnonymousClass451;
import p000X.C0RG;
import p000X.C0w1;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1GO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C29561Jx;
import p000X.C4EB;
import p000X.C4H3;
import p000X.C54046Qn1;
import p000X.C54376R3b;
import p000X.C99214kJ;
import p000X.MYM;
import p000X.RunnableC54951RUe;

/* loaded from: classes3.dex */
public final class ForegroundLocationFrameworkController implements C4H3 {
    public long A00;
    public C4EB A01;
    public C4EB A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public ListenableFuture A06;
    public final C273418w A07;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0L;
    public final C273418w A0M;
    public final Context A0N;
    public final C273418w A0K = C273518x.A00(66243);
    public final C273418w A08 = C273518x.A00(65725);

    public ForegroundLocationFrameworkController() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0N = contextA00;
        this.A0H = C27791Ba.A00(contextA00, 65619);
        this.A0G = C27791Ba.A00(contextA00, 65620);
        this.A0I = C273518x.A00(65751);
        this.A09 = C273518x.A00(131160);
        this.A0C = C273518x.A00(131236);
        this.A0F = C273518x.A00(147540);
        this.A0L = C273318u.A00(148561);
        this.A07 = C273518x.A00(148560);
        this.A0M = C273518x.A00(32774);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0A = C273318u.A01(contextA002, 115452);
        this.A0J = C273318u.A00(69306);
        this.A0B = C273518x.A00(65727);
        this.A0E = C273518x.A00(65663);
        this.A0D = C273518x.A00(132858);
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized long A00(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        synchronized (foregroundLocationFrameworkController) {
            long j = foregroundLocationFrameworkController.A00;
            if (j == 0) {
                return 0L;
            }
            return Math.max((j + A01(foregroundLocationFrameworkController)) - C273418w.A01(foregroundLocationFrameworkController.A0I), 0L);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized long A01(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        synchronized (foregroundLocationFrameworkController) {
            C273418w.A0G(foregroundLocationFrameworkController.A0F);
        }
        return 90000L;
    }

    private final synchronized void A02() {
        C4EB c4eb = this.A02;
        if (c4eb != null) {
            if (c4eb.BaV()) {
                c4eb.DGl();
            }
            this.A02 = null;
        }
        A05(this);
        ((C54376R3b) C273418w.A0D(this.A0L)).A00();
        MYM mym = (MYM) C273418w.A0D(this.A0D);
        synchronized (mym) {
            mym.A0B.clear();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized void A03(Context context, FbUserSession fbUserSession, ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        synchronized (foregroundLocationFrameworkController) {
            A05(foregroundLocationFrameworkController);
            if (A07(foregroundLocationFrameworkController)) {
                A04(context, fbUserSession, foregroundLocationFrameworkController, 0L);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized void A04(Context context, FbUserSession fbUserSession, ForegroundLocationFrameworkController foregroundLocationFrameworkController, long j) {
        synchronized (foregroundLocationFrameworkController) {
            foregroundLocationFrameworkController.A06 = ((AnonymousClass451) C273418w.A0D(foregroundLocationFrameworkController.A0J)).schedule(C0w1.A01(new RunnableC54951RUe(context, fbUserSession, foregroundLocationFrameworkController), "ForegroundLocationFrameworkController_scheduleRequestLocationWithDelay", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(129))), TimeUnit.MILLISECONDS, j);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized void A05(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        synchronized (foregroundLocationFrameworkController) {
            ListenableFuture listenableFuture = foregroundLocationFrameworkController.A06;
            if (listenableFuture != null) {
                listenableFuture.cancel(false);
                foregroundLocationFrameworkController.A06 = null;
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized void A06(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        synchronized (foregroundLocationFrameworkController) {
            if (foregroundLocationFrameworkController.A05) {
                foregroundLocationFrameworkController.A05 = false;
                foregroundLocationFrameworkController.A02();
                C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(foregroundLocationFrameworkController.A07);
                try {
                    C54046Qn1.A04(c54046Qn1, true);
                    C54046Qn1.A02(c54046Qn1, false);
                    C54046Qn1.A03(c54046Qn1, false);
                    C54046Qn1.A05(c54046Qn1, false);
                    C1BN.A09();
                    AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_app_background");
                    if (abstractC62122riA00 != null) {
                        abstractC62122riA00.A08("session_duration_ms", c54046Qn1.A0B.now() - c54046Qn1.A09);
                        abstractC62122riA00.A07("session_request_count", c54046Qn1.A00);
                        abstractC62122riA00.A07("session_scan_count", c54046Qn1.A01);
                        abstractC62122riA00.A07("session_scan_fail_count", c54046Qn1.A02);
                        abstractC62122riA00.A07("session_scan_success_count", c54046Qn1.A03);
                        abstractC62122riA00.A07("session_write_count", c54046Qn1.A04);
                        abstractC62122riA00.A07("session_write_fail_count", c54046Qn1.A05);
                        abstractC62122riA00.A07("session_write_success_count", c54046Qn1.A06);
                        abstractC62122riA00.A03();
                    }
                    c54046Qn1.A09 = Long.MIN_VALUE;
                    c54046Qn1.A00 = Integer.MIN_VALUE;
                    c54046Qn1.A01 = Integer.MIN_VALUE;
                    c54046Qn1.A02 = Integer.MIN_VALUE;
                    c54046Qn1.A03 = Integer.MIN_VALUE;
                    c54046Qn1.A04 = Integer.MIN_VALUE;
                    c54046Qn1.A05 = Integer.MIN_VALUE;
                    c54046Qn1.A06 = Integer.MIN_VALUE;
                } catch (IllegalStateException unused) {
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized boolean A07(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        boolean z;
        synchronized (foregroundLocationFrameworkController) {
            if (((C1GO) C273418w.A0D(foregroundLocationFrameworkController.A08)).A0J()) {
                z = A08(foregroundLocationFrameworkController);
            }
        }
        return z;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.location.foreground.ForegroundLocationFrameworkController) */
    public static final synchronized boolean A08(ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        boolean zA1W;
        synchronized (foregroundLocationFrameworkController) {
            zA1W = C18O.A1W(((C99214kJ) C273418w.A0D(foregroundLocationFrameworkController.A0C)).A04(), C0RG.A0N);
        }
        return zA1W;
    }

    @Override // p000X.C4H3
    public void AG0() {
        C1BN.A09();
        A02();
    }
}
