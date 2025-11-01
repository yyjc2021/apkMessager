package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9uC */
/* loaded from: classes5.dex */
public final class C208049uC {
    public int A00;
    public Handler A01;
    public C273418w A02;
    public C273418w A03;
    public C4BO A04;
    public Object A05;
    public Runnable A06;

    @NeverInline
    public static final void A00(C208049uC c208049uC) {
        c208049uC.A01.removeCallbacks(c208049uC.A06);
        C78343kV.A03.A05("RoomsAppDeathObserver", "Clearing rooms funnel session id", C18N.A1Z());
        AbstractC12450a4.A01(c208049uC.A05);
        C19510oB.A05(AbstractC19630oQ.A9o);
    }
}
