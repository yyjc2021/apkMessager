package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* renamed from: X.NlH */
/* loaded from: classes9.dex */
public final class C49281NlH implements InterfaceC162087iA {
    public final C0M4 A00 = C271918d.A00(131558);
    public final C0M4 A01 = C271818c.A00(131449);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) throws Throwable {
        String str;
        short s;
        if (!c51k.A01()) {
            return true;
        }
        C0M4 c0m4 = this.A01;
        NFH nfh = (NFH) c0m4.get();
        AtomicBoolean atomicBoolean = nfh.A04;
        if (atomicBoolean.getAndSet(true)) {
            return true;
        }
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(nfh.A02);
        short s2 = 2;
        try {
            quickPerformanceLoggerA0V.markerStart(44236803);
            ViewerContext viewerContextAx1 = ((C4BJ) nfh.A01.get()).Ax1();
            str = viewerContextAx1 != ViewerContext.A01 ? viewerContextAx1.mUserId : null;
            nfh.A00 = str;
            s = 105;
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (str != null) {
                quickPerformanceLoggerA0V.markerPoint(44236803, "user_logged_in");
                C28051Cd c28051Cd = NFH.A05;
                String str2 = nfh.A00;
                C28051Cd c28051CdA0S = str2 == null ? null : C18N.A0S(c28051Cd, str2);
                C28051Cd c28051Cd2 = NFH.A06;
                String str3 = nfh.A00;
                C28051Cd c28051CdA0S2 = str3 == null ? null : C18N.A0S(c28051Cd2, str3);
                if (c28051CdA0S != null && c28051CdA0S2 != null) {
                    C0M4 c0m42 = nfh.A03;
                    boolean zA1S = AbstractC93754aD.A1S(((System.currentTimeMillis() - C18N.A0Q(c0m42).AxM(c28051CdA0S, 0L)) > 21600000L ? 1 : ((System.currentTimeMillis() - C18N.A0Q(c0m42).AxM(c28051CdA0S, 0L)) == 21600000L ? 0 : -1)));
                    boolean zA1O = AnonymousClass001.A1O((C18N.A0Q(c0m42).AxM(c28051CdA0S2, 0L) > (System.currentTimeMillis() / 86400000) ? 1 : (C18N.A0Q(c0m42).AxM(c28051CdA0S2, 0L) == (System.currentTimeMillis() / 86400000) ? 0 : -1)));
                    if (!zA1S && !zA1O) {
                        quickPerformanceLoggerA0V.markerEnd(44236803, (short) 2);
                        try {
                            NF8 nf8 = (NF8) this.A00.get();
                            AbstractC93744aC.A17(FbInjector.A00());
                            C0M4 c0m43 = nf8.A00;
                            if (C18N.A1X(C1CO.A09(c0m43), 36311921263186009L)) {
                                AbstractC44810L6p.A1I(AbstractC93744aC.A0b(65552));
                                boolean zA1X = C18N.A1X(C1CO.A09(c0m43), 36311921263775839L);
                                int iA08 = C18N.A08(C1CO.A09(c0m43), 36593396240549347L);
                                if (!zA1X || new Random().nextInt(iA08) + 1 == 1) {
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(nf8.A01), C18M.A00(1028));
                                    Map mapA00 = nf8.A00();
                                    if (!mapA00.isEmpty()) {
                                        QuickPerformanceLogger quickPerformanceLoggerA0V2 = C18N.A0V(nf8.A02);
                                        AbstractC44810L6p.A1I(AbstractC93744aC.A0b(65552));
                                        c0m43.get();
                                        boolean zA0C = C1CO.A0C(36311921263775839L);
                                        try {
                                            try {
                                                quickPerformanceLoggerA0V2.markerStart(44236802);
                                                if (!zA0C && c62112rgA0A.isSampled()) {
                                                    c62112rgA0A.A7f("provider_data", AbstractC47384MhF.A00(mapA00).toString());
                                                    c62112rgA0A.A0E(AbstractC76793hO.A00(530));
                                                    c62112rgA0A.Beo();
                                                }
                                                quickPerformanceLoggerA0V2.markerEnd(44236802, (short) 2);
                                            } catch (JSONException e) {
                                                AbstractC17300kB.A09("FB4ABigFootReporter", "Json parsing failed for the big foot event", e);
                                                quickPerformanceLoggerA0V2.markerEnd(44236802, (short) 3);
                                            }
                                        } catch (Throwable th2) {
                                            quickPerformanceLoggerA0V2.markerEnd(44236802, (short) 2);
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            return true;
                        } finally {
                            ((NFH) c0m4.get()).A00();
                        }
                    }
                    atomicBoolean.set(false);
                    s = 477;
                }
                quickPerformanceLoggerA0V.markerEnd(44236803, s);
                return true;
            }
            atomicBoolean.set(false);
            quickPerformanceLoggerA0V.markerEnd(44236803, s);
            return true;
        } catch (Throwable th3) {
            th = th3;
            s2 = 105;
            quickPerformanceLoggerA0V.markerEnd(44236803, s2);
            throw th;
        }
    }
}
