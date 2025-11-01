package p000X;

import android.content.Context;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2pE */
/* loaded from: classes2.dex */
public final class C60762pE {
    public boolean A00;
    public final C59992nu A01;
    public final C60752pD A02;
    public final Object A03;
    public final Map A04;
    public final Context A05;
    public final Executor A06;

    public C60762pE(Context context, C59992nu c59992nu, C60752pD c60752pD, Executor executor) {
        C24750yX.A0G(c59992nu, 2);
        C24750yX.A0G(executor, 3);
        C24750yX.A0G(c60752pD, 4);
        this.A05 = context;
        this.A01 = c59992nu;
        this.A06 = executor;
        this.A02 = c60752pD;
        this.A03 = new Object();
        this.A04 = new LinkedHashMap();
    }

    public static final void A00(C60762pE c60762pE, long j) {
        synchronized (c60762pE.A03) {
            c60762pE.A04.remove(Long.valueOf(j));
        }
    }

    public final C60942pY A01(final C3L3 c3l3, final boolean z) {
        String str;
        String str2;
        C24750yX.A0G(c3l3, 0);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A02.A00;
        int i = c3l3.A00;
        lightweightQuickPerformanceLogger.markerStartWithCancelPolicy(11351645, false, i);
        lightweightQuickPerformanceLogger.markerAnnotate(11351645, i, "modules", (String[]) c3l3.A02.toArray(new String[0]));
        lightweightQuickPerformanceLogger.markerAnnotate(11351645, i, "is_deferred", z);
        synchronized (this) {
            if (!this.A00) {
                try {
                    final C59992nu c59992nu = this.A01;
                    c59992nu.A04(new AbstractC49669Ntd(c59992nu, this) { // from class: X.34p
                        public final /* synthetic */ C60762pE A00;

                        {
                            this.A00 = this;
                            super.A00 = c59992nu;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }

                        public static final void A00(NGZ ngz, Integer num) {
                            Iterator it = C18N.A0y(ngz.A0A).iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                C02C c02cA00 = C02C.A06.A00();
                                C24750yX.A0F(strA0h);
                                c02cA00.A01(strA0h, num);
                            }
                        }

                        @Override // p000X.AbstractC49669Ntd
                        public void A02(long j, Throwable th) {
                            Map map;
                            Long lValueOf;
                            C3L3 c3l32;
                            Object obj;
                            C60932pX c60932pX;
                            C60762pE c60762pE = this.A00;
                            Object obj2 = c60762pE.A03;
                            synchronized (obj2) {
                                map = c60762pE.A04;
                                lValueOf = Long.valueOf(j);
                                C3I0 c3i0 = (C3I0) map.get(lValueOf);
                                c3l32 = c3i0 != null ? c3i0.A02 : null;
                            }
                            if (c3l32 != null) {
                                C60752pD c60752pD = c60762pE.A02;
                                String message = th.getMessage();
                                if (message == null) {
                                    message = "onStateFetchFailure";
                                }
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c60752pD.A00;
                                int i2 = c3l32.A00;
                                lightweightQuickPerformanceLogger2.markerPoint(11351645, i2, "state_fetch_failed");
                                lightweightQuickPerformanceLogger2.markerAnnotate(11351645, i2, "state_fetch_error", message);
                            }
                            synchronized (obj2) {
                                obj = map.get(lValueOf);
                            }
                            if (obj != null) {
                                c60932pX = ((C3I0) obj).A01;
                            } else {
                                C18960nH.A0N("OxygenInstaller", "Session id doesn't exist: %s. Return a new TaskCompleter", lValueOf);
                                c60932pX = new C60932pX();
                            }
                            c60932pX.A01(AnonymousClass001.A0T(AbstractC10760Rg.A0W("Failed to fetch state of OxygenInstaller session ", j)));
                            C60762pE.A00(c60762pE, j);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:21:0x00d8 A[PHI: r0 r3 r4 r5 r7
                          0x00d8: PHI (r0v12 X.3JS) = (r0v11 X.3JS), (r0v25 X.3JS) binds: [B:20:0x00d6, B:17:0x009a] A[DONT_GENERATE, DONT_INLINE]
                          0x00d8: PHI (r3v1 X.3L3) = (r3v0 X.3L3), (r3v4 X.3L3) binds: [B:20:0x00d6, B:17:0x009a] A[DONT_GENERATE, DONT_INLINE]
                          0x00d8: PHI (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:20:0x00d6, B:17:0x009a] A[DONT_GENERATE, DONT_INLINE]
                          0x00d8: PHI (r5v2 com.facebook.quicklog.LightweightQuickPerformanceLogger) = 
                          (r5v1 com.facebook.quicklog.LightweightQuickPerformanceLogger)
                          (r5v4 com.facebook.quicklog.LightweightQuickPerformanceLogger)
                         binds: [B:20:0x00d6, B:17:0x009a] A[DONT_GENERATE, DONT_INLINE]
                          0x00d8: PHI (r7v2 X.2pY) = (r7v1 X.2pY), (r7v5 X.2pY) binds: [B:20:0x00d6, B:17:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x00fd  */
                        @Override // p000X.AbstractC49669Ntd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void A03(NGZ ngz) {
                            C3I0 c3i0;
                            C3L3 c3l32;
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2;
                            int i2;
                            C60942pY c60942pY;
                            C3JS c3js;
                            short s;
                            String message;
                            C60762pE c60762pE = this.A00;
                            synchronized (c60762pE.A03) {
                                long j = ngz.A02;
                                Map map = c60762pE.A04;
                                Long lValueOf = Long.valueOf(j);
                                c3i0 = (C3I0) map.get(lValueOf);
                                if (c3i0 == null) {
                                    C18960nH.A0N("OxygenInstaller", "Session id doesn't exist: %s", lValueOf);
                                    c3i0 = new C3I0(new C60932pX(), new C3L3(EnumC60882pR.A04, C18N.A0y(ngz.A0A)));
                                    map.put(lValueOf, c3i0);
                                }
                            }
                            int iOrdinal = ngz.A05.ordinal();
                            Integer numValueOf = null;
                            if (iOrdinal == 2) {
                                C60752pD c60752pD = c60762pE.A02;
                                c3l32 = c3i0.A02;
                                int i3 = ngz.A04.mReasonId;
                                C24750yX.A0G(c3l32, 0);
                                lightweightQuickPerformanceLogger2 = c60752pD.A00;
                                int i4 = c3l32.A00;
                                i2 = 11351645;
                                lightweightQuickPerformanceLogger2.markerPoint(11351645, i4, "api_call_end");
                                lightweightQuickPerformanceLogger2.markerAnnotate(11351645, i4, "oxygen_error_code", i3);
                                C60932pX c60932pX = c3i0.A01;
                                C3JS c3js2 = new C3JS(null, null, 2);
                                c60942pY = c60932pX.A00;
                                c60942pY.A07(c3js2);
                                C60762pE.A00(c60762pE, ngz.A02);
                                A00(ngz, C0RG.A0N);
                                c3js = (C3JS) c60942pY.A04();
                                if (c3js != null) {
                                }
                            } else {
                                if (iOrdinal != 1) {
                                    if (iOrdinal == 8) {
                                        C60752pD c60752pD2 = c60762pE.A02;
                                        C3L3 c3l33 = c3i0.A02;
                                        C24750yX.A0G(c3l33, 0);
                                        c60752pD2.A00.markerAnnotate(11351645, c3l33.A00, "user_action_required", true);
                                        return;
                                    }
                                    return;
                                }
                                C60752pD c60752pD3 = c60762pE.A02;
                                c3l32 = c3i0.A02;
                                int i5 = ngz.A04.mReasonId;
                                C24750yX.A0G(c3l32, 0);
                                lightweightQuickPerformanceLogger2 = c60752pD3.A00;
                                int i6 = c3l32.A00;
                                i2 = 11351645;
                                lightweightQuickPerformanceLogger2.markerPoint(11351645, i6, "api_call_end");
                                lightweightQuickPerformanceLogger2.markerAnnotate(11351645, i6, "oxygen_error_code", i5);
                                C60932pX c60932pX2 = c3i0.A01;
                                C3JS c3js3 = new C3JS(null, null, 1);
                                c60942pY = c60932pX2.A00;
                                c60942pY.A07(c3js3);
                                C60762pE.A00(c60762pE, ngz.A02);
                                A00(ngz, C0RG.A0C);
                                c3js = (C3JS) c60942pY.A04();
                                if (c3js != null) {
                                    numValueOf = Integer.valueOf(c3js.A00);
                                }
                            }
                            Exception excA03 = c60942pY.A03();
                            if (excA03 != null && (message = excA03.getMessage()) != null) {
                                lightweightQuickPerformanceLogger2.markerAnnotate(i2, c3l32.A00, "install_exception", message);
                            }
                            int i7 = c3l32.A00;
                            if (numValueOf != null) {
                                s = numValueOf.intValue() != 1 ? (short) 3 : (short) 2;
                            }
                            lightweightQuickPerformanceLogger2.markerEnd(i2, i7, s);
                        }
                    });
                    this.A00 = true;
                } catch (SecurityException e) {
                    e = e;
                    String message = e.getMessage();
                    if (message == null) {
                        message = AnonymousClass000.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                    }
                    lightweightQuickPerformanceLogger.markerAnnotate(11351645, i, "listener_error", message);
                    str = "OxygenInstaller";
                    str2 = "Unable to register listener";
                    C18960nH.A0H(str, str2, e);
                    final C60932pX c60932pX = new C60932pX();
                    this.A06.execute(new Runnable() { // from class: X.3Zs
                        public static final String __redex_internal_original_name = "OxygenInstaller$startInstall$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C60762pE c60762pE = this;
                            C3L3 c3l32 = c3l3;
                            C60932pX c60932pX2 = c60932pX;
                            boolean z2 = z;
                            Set set = c3l32.A02;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : set) {
                                if (C02A.A03.A00().A01((String) obj) != null) {
                                    arrayListA0t.add(obj);
                                }
                            }
                            List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                            if (listA0m.isEmpty()) {
                                C18960nH.A0F("OxygenInstaller", "Empty module names list in request. Returning success.");
                                C60932pX.A00(c60932pX2, new C3JS(null, null, 1));
                                return;
                            }
                            try {
                                c60762pE.A02.A00.markerPoint(11351645, c3l32.A00, "api_call_start");
                                long jA03 = c60762pE.A01.A03(listA0m, z2);
                                if (jA03 == -1) {
                                    c60932pX2.A01(AnonymousClass001.A0T("Installation failed. Oxygen returned INVALID_SESSION_ID."));
                                    return;
                                }
                                synchronized (c60762pE.A03) {
                                    c60762pE.A04.put(Long.valueOf(jA03), new C3I0(c60932pX2, c3l32));
                                }
                            } catch (Throwable th) {
                                C18960nH.A0H("OxygenInstaller", "exception thrown while installing.", th);
                                C60752pD c60752pD = c60762pE.A02;
                                String message2 = th.getMessage();
                                if (message2 == null) {
                                    message2 = "Throwable";
                                }
                                c60752pD.A00.markerAnnotate(11351645, c3l32.A00, "request_error", message2);
                                String message3 = th.getMessage();
                                if (message3 == null) {
                                    message3 = "installation failed.";
                                }
                                c60932pX2.A01(AnonymousClass001.A0T(message3));
                            }
                        }
                    });
                    return c60932pX.A00;
                } catch (Throwable th) {
                    e = th;
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = "Throwable";
                    }
                    lightweightQuickPerformanceLogger.markerAnnotate(11351645, i, "listener_error", message2);
                    str = "OxygenInstaller";
                    str2 = "Oxygen request failed";
                    C18960nH.A0H(str, str2, e);
                    final C60932pX c60932pX2 = new C60932pX();
                    this.A06.execute(new Runnable() { // from class: X.3Zs
                        public static final String __redex_internal_original_name = "OxygenInstaller$startInstall$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C60762pE c60762pE = this;
                            C3L3 c3l32 = c3l3;
                            C60932pX c60932pX22 = c60932pX2;
                            boolean z2 = z;
                            Set set = c3l32.A02;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : set) {
                                if (C02A.A03.A00().A01((String) obj) != null) {
                                    arrayListA0t.add(obj);
                                }
                            }
                            List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                            if (listA0m.isEmpty()) {
                                C18960nH.A0F("OxygenInstaller", "Empty module names list in request. Returning success.");
                                C60932pX.A00(c60932pX22, new C3JS(null, null, 1));
                                return;
                            }
                            try {
                                c60762pE.A02.A00.markerPoint(11351645, c3l32.A00, "api_call_start");
                                long jA03 = c60762pE.A01.A03(listA0m, z2);
                                if (jA03 == -1) {
                                    c60932pX22.A01(AnonymousClass001.A0T("Installation failed. Oxygen returned INVALID_SESSION_ID."));
                                    return;
                                }
                                synchronized (c60762pE.A03) {
                                    c60762pE.A04.put(Long.valueOf(jA03), new C3I0(c60932pX22, c3l32));
                                }
                            } catch (Throwable th2) {
                                C18960nH.A0H("OxygenInstaller", "exception thrown while installing.", th2);
                                C60752pD c60752pD = c60762pE.A02;
                                String message22 = th2.getMessage();
                                if (message22 == null) {
                                    message22 = "Throwable";
                                }
                                c60752pD.A00.markerAnnotate(11351645, c3l32.A00, "request_error", message22);
                                String message3 = th2.getMessage();
                                if (message3 == null) {
                                    message3 = "installation failed.";
                                }
                                c60932pX22.A01(AnonymousClass001.A0T(message3));
                            }
                        }
                    });
                    return c60932pX2.A00;
                }
            }
        }
        final C60932pX c60932pX22 = new C60932pX();
        this.A06.execute(new Runnable() { // from class: X.3Zs
            public static final String __redex_internal_original_name = "OxygenInstaller$startInstall$1";

            @Override // java.lang.Runnable
            public final void run() {
                C60762pE c60762pE = this;
                C3L3 c3l32 = c3l3;
                C60932pX c60932pX222 = c60932pX22;
                boolean z2 = z;
                Set set = c3l32.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : set) {
                    if (C02A.A03.A00().A01((String) obj) != null) {
                        arrayListA0t.add(obj);
                    }
                }
                List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                if (listA0m.isEmpty()) {
                    C18960nH.A0F("OxygenInstaller", "Empty module names list in request. Returning success.");
                    C60932pX.A00(c60932pX222, new C3JS(null, null, 1));
                    return;
                }
                try {
                    c60762pE.A02.A00.markerPoint(11351645, c3l32.A00, "api_call_start");
                    long jA03 = c60762pE.A01.A03(listA0m, z2);
                    if (jA03 == -1) {
                        c60932pX222.A01(AnonymousClass001.A0T("Installation failed. Oxygen returned INVALID_SESSION_ID."));
                        return;
                    }
                    synchronized (c60762pE.A03) {
                        c60762pE.A04.put(Long.valueOf(jA03), new C3I0(c60932pX222, c3l32));
                    }
                } catch (Throwable th2) {
                    C18960nH.A0H("OxygenInstaller", "exception thrown while installing.", th2);
                    C60752pD c60752pD = c60762pE.A02;
                    String message22 = th2.getMessage();
                    if (message22 == null) {
                        message22 = "Throwable";
                    }
                    c60752pD.A00.markerAnnotate(11351645, c3l32.A00, "request_error", message22);
                    String message3 = th2.getMessage();
                    if (message3 == null) {
                        message3 = "installation failed.";
                    }
                    c60932pX222.A01(AnonymousClass001.A0T(message3));
                }
            }
        });
        return c60932pX22.A00;
    }
}
