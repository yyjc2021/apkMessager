package p000X;

import android.content.Context;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.voltron.download.scheduledinstaller.OxygenScheduledInstallerJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68693Cq {
    public C60942pY A04(final C3L3 c3l3) {
        C60932pX c60932pX;
        if (this instanceof C60312oR) {
            final C60312oR c60312oR = (C60312oR) this;
            C60172oC c60172oC = c60312oR.A03;
            C60322oT c60322oT = c60312oR.A01;
            if (c60322oT != null) {
                c60322oT.A00.markerStart(11345739, c3l3.A00);
            }
            final ArrayList arrayListA0t = AnonymousClass001.A0t();
            Set set = c3l3.A02;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C02B c02b = C02A.A03;
                Integer numA00 = c02b.A00().A00(strA0h);
                Integer num = C0RG.A00;
                if (numA00 == num) {
                    if (c02b.A00().A01(strA0h) != null) {
                        AnonymousClass027 anonymousClass027 = c60312oR.A04;
                        Context context = c60312oR.A02;
                        boolean zA0Q = C24750yX.A0Q(0, context, strA0h);
                        Integer num2 = AnonymousClass027.A02(anonymousClass027.A03(context, strA0h)) ? C0RG.A0C : C0RG.A0N;
                        C02C c02cA00 = C02C.A06.A00();
                        synchronized (c02cA00) {
                            C24750yX.A0G(num2, zA0Q ? 1 : 0);
                            int iA00 = C0OB.A00(strA0h);
                            if (C0OB.A02(iA00)) {
                                if (c02cA00.A04[iA00] == num) {
                                    C02C.A00(c02cA00, num2, iA00);
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                if (c02b.A00().A00(strA0h) == C0RG.A0N) {
                    arrayListA0t.add(strA0h);
                }
            }
            C02C c02cA002 = C02C.A06.A00();
            C24750yX.A0G(c02cA002, 1);
            C678135u c678135u = new C678135u();
            c678135u.A00 = c02cA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c60932pX = new C60932pX();
            C60322oT c60322oT2 = c60312oR.A01;
            C678035t c678035t = new C678035t();
            c678035t.A00 = c60932pX;
            c678035t.A01 = c60322oT2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            M21[] m21Arr = {c678135u, c678035t};
            int i = c3l3.A00;
            M21[] m21Arr2 = (M21[]) AbstractC061004r.A0C(m21Arr).toArray(new M21[0]);
            C24750yX.A0G(m21Arr2, 3);
            NGX ngx = new NGX();
            ngx.A01 = i;
            ngx.A03 = c3l3;
            ngx.A05 = m21Arr2;
            ngx.A04 = new AtomicInteger();
            ngx.A00 = -1;
            ngx.A02 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (set.size() == 0) {
                C18960nH.A0G("FacebookVoltronDownloader", "startDownload called with no modules!");
                C60932pX.A00(c60932pX, new C3JS(null, null, 3));
            } else {
                C06F c06fA0E = C18O.A0E(c60172oC.A00, "AppModules::PrevDownload");
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    c06fA0E.A0C(AnonymousClass001.A0h(it2), true);
                }
                c06fA0E.A05();
                Executor executor = c60312oR.A09;
                executor.execute(new OEI(c3l3, ngx, c60312oR));
                if (!arrayListA0t.isEmpty()) {
                    C60322oT c60322oT3 = c60312oR.A01;
                    if (c60322oT3 != null) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c60322oT3.A00;
                        lightweightQuickPerformanceLogger.markerPoint(11345739, i, "on_request_oxygen");
                        lightweightQuickPerformanceLogger.markerAnnotate(11345739, "oxygen_modules", C18O.A1b(arrayListA0t, 0));
                    }
                    executor.execute(new Runnable() { // from class: X.3ZQ
                        public static final String __redex_internal_original_name = "FacebookVoltronDownloader$startDownloadInner$2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C60312oR c60312oR2 = c60312oR;
                            C3L3 c3l32 = c3l3;
                            List list = arrayListA0t;
                            if (c60312oR2.A00 != null) {
                                if (!c60312oR2.A0A.getAndSet(true)) {
                                    try {
                                        C59992nu c59992nu = c60312oR2.A00;
                                        C24750yX.A0F(c59992nu);
                                        c59992nu.A04(new C49668Ntc(c60312oR2));
                                    } catch (SecurityException e) {
                                        C18960nH.A0Q("FacebookVoltronDownloader", e, "Unable to register listener");
                                    } catch (Throwable th) {
                                        C18960nH.A0H("FacebookVoltronDownloader", "Oxygen request failed", th);
                                    }
                                }
                                try {
                                    if (c60312oR2.A0B) {
                                        OxygenScheduledInstallerJobService.A05.A02(c60312oR2.A02, c60312oR2.A03.A00, list);
                                        return;
                                    }
                                    C59992nu c59992nu2 = c60312oR2.A00;
                                    C24750yX.A0F(c59992nu2);
                                    c59992nu2.A03(list, true);
                                } catch (Throwable th2) {
                                    C18960nH.A0I("FacebookVoltronDownloader", "Oxygen install request failure on deferred install", th2);
                                    if (c60312oR2.A01 != null) {
                                        String message = th2.getMessage();
                                        C60322oT c60322oT4 = c60312oR2.A01;
                                        C24750yX.A0F(c60322oT4);
                                        if (message == null) {
                                            message = "";
                                        }
                                        C24750yX.A0G(c3l32, 0);
                                        c60322oT4.A00.markerPoint(11345739, c3l32.A00, "oxygen_failure", message);
                                    }
                                }
                            }
                        }
                    });
                }
            }
        } else {
            if (!(this instanceof C60742pC)) {
                C60942pY c60942pY = new C60942pY();
                c60942pY.A07(new C3JS(null, null, 4));
                return c60942pY;
            }
            C60742pC c60742pC = (C60742pC) this;
            C60732pA c60732pA = c60742pC.A01;
            if (c60732pA != null) {
                Function1 function1 = c60732pA.A00;
                C1DO c1do = C1DO.A09;
                C24750yX.A0D(c1do);
                function1.invoke(c1do);
            }
            c60932pX = new C60932pX();
            AbstractC677835r abstractC677835r = c60742pC.A0D;
            if (abstractC677835r != null) {
                int i2 = c3l3.A00;
                abstractC677835r.A06(c3l3, i2);
                String str = c60742pC.A0H;
                if (str != null) {
                    abstractC677835r.A0E(i2, str);
                }
            }
            c60742pC.A0G.ANR(AnonymousClass001.A0v(c3l3.A02));
            C3I0 c3i0 = new C3I0(c60932pX, c3l3);
            synchronized (c60742pC) {
                if (abstractC677835r != null) {
                    abstractC677835r.A0J(c3l3);
                }
                c60742pC.A0J.offer(c3i0);
                C60742pC.A02(c60742pC);
            }
        }
        return c60932pX.A00;
    }

    public final C60942pY DC3(C3L3 c3l3) {
        C24750yX.A0G(c3l3, 0);
        return A04(c3l3);
    }
}
