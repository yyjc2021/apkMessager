package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GQM {
    public static final C34226GDj A0G = new C34226GDj(TriState.UNSET, false, false, false, false, false, false, false);
    public long A00;
    public long A01;
    public long A02;
    public Boolean A03;
    public Long A04;
    public boolean A05;
    public final Context A06;
    public final Context A07;
    public final C0NH A08;
    public final C0Js A09;
    public final C0M4 A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final Map A0D;
    public final Map A0E;
    public final ThreadFactory A0F;

    public GQM() {
        long j;
        Context contextA00 = FbInjector.A00();
        C0NH c0nhA0D = C18O.A0D();
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        ThreadFactory threadFactory = (ThreadFactory) C272118f.A01(148422);
        C18Q.A0J(1, contextA00, c0nhA0D, c0Js, threadFactory);
        this.A06 = contextA00;
        this.A08 = c0nhA0D;
        this.A09 = c0Js;
        this.A0F = threadFactory;
        this.A0C = C273318u.A01(contextA00, 65552);
        this.A0D = AnonymousClass001.A0w();
        this.A0E = AnonymousClass001.A0w();
        this.A0B = C273318u.A00(101248);
        if (AbstractC93734aB.A11() == C02P.A0D || !(!((C4BJ) C272118f.A01(66262)).BYw())) {
            this.A05 = true;
            this.A00 = 43200000L;
            j = 400;
        } else {
            this.A00 = 10000L;
            j = 3000;
        }
        this.A02 = j;
        this.A0A = C271818c.A00(100679);
        this.A07 = FbInjector.A00();
        this.A03 = null;
        this.A01 = -1L;
    }

    private final FU6 A00(FbUserSession fbUserSession, G0M g0m, String str, long j) {
        FU6 fu6;
        Map map = this.A0E;
        synchronized (map) {
            Object obj = map.get(str);
            Object obj2 = obj;
            if (obj == null) {
                Thread threadNewThread = this.A0F.newThread(new HET(fbUserSession, g0m, this, str));
                C24750yX.A0C(threadNewThread);
                FU6 fu62 = new FU6();
                fu62.A01 = threadNewThread;
                fu62.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str != null) {
                    map.put(str, fu62);
                }
                fu62.A01.start();
                obj2 = fu62;
            }
            fu6 = (FU6) obj2;
        }
        return fu6;
    }

    public C34226GDj A01(String str) {
        int andIncrement;
        Object obj;
        C34226GDj c34226GDj;
        C02M.A05("MessengerUserUtils.getUserStatusInApp", 142969926);
        try {
            G0M g0m = new G0M(AbstractC22358AkJ.A0N(FbInjector.A00()), this);
            long jNow = this.A09.now();
            FbUserSession fbUserSessionA04 = C273418w.A04(this.A0C);
            Map map = this.A0D;
            synchronized (map) {
                try {
                    Object obj2 = map.get(str);
                    FU5 fu5 = (FU5) obj2;
                    if (fu5 != null) {
                        long j = jNow - fu5.A00;
                        Long lValueOf = this.A04;
                        if (lValueOf == null) {
                            C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0b(65552));
                            lValueOf = Long.valueOf(((C34198GCb) this.A0A.get()).A01("269") ? C18N.A0B(C1CO.A08(), 36594444211980502L) : 10000L);
                            this.A04 = lValueOf;
                        }
                        if (j > lValueOf.longValue()) {
                            C07260Aa.A02(map).remove(str);
                            obj2 = null;
                        }
                    }
                    FU5 fu52 = (FU5) obj2;
                    if (fu52 != null) {
                        if (this.A05 && jNow - fu52.A00 > this.A00) {
                            A00(fbUserSessionA04, g0m, str, jNow);
                        }
                        c34226GDj = fu52.A01;
                    } else {
                        FU6 fu6A00 = A00(fbUserSessionA04, g0m, str, jNow);
                        C0M4 c0m4 = this.A0B.A00;
                        C34397GPi c34397GPi = (C34397GPi) c0m4.get();
                        if (C34397GPi.A01(c34397GPi)) {
                            andIncrement = c34397GPi.A03.getAndIncrement();
                            C0M4 c0m42 = c34397GPi.A02.A00;
                            C18N.A0W(c0m42).markerStart(24461564, andIncrement);
                            String strA01 = AbstractC65092x8.A01(c34397GPi.A00, (C45661za) C273418w.A0D(c34397GPi.A01));
                            C24750yX.A0C(strA01);
                            C18N.A0W(c0m42).markerAnnotate(24461564, "source_app", strA01);
                        } else {
                            andIncrement = 0;
                        }
                        C34397GPi c34397GPi2 = (C34397GPi) c0m4.get();
                        if (C34397GPi.A01(c34397GPi2)) {
                            C273418w.A0C(c34397GPi2.A02).markerAnnotate(24461564, AbstractC36434HSp.A00(129), "messenger");
                        }
                        long jMax = Math.max(0L, this.A02 - (jNow - fu6A00.A00));
                        if (jMax > 0) {
                            try {
                                fu6A00.A01.join(jMax);
                            } catch (InterruptedException unused) {
                            }
                        }
                        synchronized (map) {
                            obj = map.get(str);
                        }
                        try {
                            FU5 fu53 = (FU5) obj;
                            if (fu53 == null || (c34226GDj = fu53.A01) == null) {
                                C18960nH.A0F("BaseAppUserStatusUtils", "Remote app took too long to respond, using default status.");
                                C34397GPi.A00((C34397GPi) c0m4.get(), "timeout");
                                c34226GDj = A0G;
                            }
                            C34397GPi c34397GPi3 = (C34397GPi) c0m4.get();
                            if (C34397GPi.A01(c34397GPi3)) {
                                C273418w.A0C(c34397GPi3.A02).markerEnd(24461564, andIncrement, (short) 2);
                            }
                        } catch (Throwable th) {
                            C34397GPi c34397GPi4 = (C34397GPi) c0m4.get();
                            if (!C34397GPi.A01(c34397GPi4)) {
                                throw th;
                            }
                            C273418w.A0C(c34397GPi4.A02).markerEnd(24461564, andIncrement, (short) 2);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C02M.A00(1340628645);
            return c34226GDj;
        } catch (Throwable th3) {
            C02M.A00(851720504);
            throw th3;
        }
    }
}
