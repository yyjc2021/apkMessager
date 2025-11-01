package p000X;

import com.facebook.base.startup.injectionreporter.impl.EarlyInjectionReporterImpl;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.18m */
/* loaded from: classes2.dex */
public final class C272818m implements C0MI {
    public Integer A00;
    public final C273418w A01 = C273518x.A00(16422);
    public final C273418w A03 = C273518x.A00(65750);
    public final C273418w A02 = C273518x.A00(66012);
    public final C273418w A04 = C273518x.A00(131128);
    public final AtomicBoolean A05 = new AtomicBoolean();
    public final AtomicBoolean A06 = new AtomicBoolean();
    public final AtomicInteger A07 = new AtomicInteger(2);

    public static final void A00(C272818m c272818m) {
        if (c272818m.A07.decrementAndGet() == 0) {
            BackgroundStartupDetector.Companion.A04(new C0KI() { // from class: X.1hk
                public final /* synthetic */ long A00;

                public C36421hk(long j) {
                    j = j;
                }

                @Override // p000X.C0KI
                public final void Bw7(int i, boolean z) {
                    C272818m c272818m2 = this.A01;
                    ((Executor) c272818m2.A01.A00.get()).execute(new Runnable() { // from class: X.1hn
                        public static final String __redex_internal_original_name = "AppInitMetricTracker$onRequirementComplete$1$1";
                        public final /* synthetic */ int A00;
                        public final /* synthetic */ long A01;
                        public final /* synthetic */ boolean A03;

                        public RunnableC36451hn(int i2, long j, boolean z2) {
                            j = j;
                            i = i2;
                            z = z2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C272818m c272818m22 = c272818m;
                            Integer num = c272818m22.A00;
                            if (num == null) {
                                throw AnonymousClass001.A0O();
                            }
                            int iIntValue = num.intValue();
                            long j = j;
                            int i2 = i;
                            boolean z2 = z;
                            C02M.A05("AppInitMetricTracker.onAppInitEnd", -617702276);
                            try {
                                C0M4 c0m4 = c272818m22.A04.A00;
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "maxConcurrentInits", Runtime.getRuntime().availableProcessors() + 1);
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "isForeground", z2);
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "coldStartMode", i2);
                                String strA03 = C17890lF.A00().A03();
                                if (strA03 != null) {
                                    ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "processShortName", strA03);
                                }
                                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
                                C08600Gd c08600Gd = C08600Gd.A00;
                                String str = c08600Gd.A09;
                                if (str == null) {
                                    str = C0Z3.A04;
                                }
                                lightweightQuickPerformanceLogger.markerAnnotate(iIntValue, "firstComponentName", str);
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "firstComponentType", (c08600Gd.A09 != null || C0Z3.A04 == null) ? c08600Gd.A0A : "provider");
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "tentativeFirstComponentIsAProviderName", C0Z3.A04);
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerAnnotate(iIntValue, "firstIntentAction", c08600Gd.A0B);
                                c272818m22.A02.A00.get();
                                C272818m.A01(c272818m22, C0RG.A00, "qpl", iIntValue);
                                C272818m.A01(c272818m22, C0RG.A01, "mobileConfig", iIntValue);
                                C272818m.A01(c272818m22, C0RG.A0C, "sessionlessMobileConfig", iIntValue);
                                C272818m.A01(c272818m22, C0RG.A0N, "loggedInUserSessionManager", iIntValue);
                                C272818m.A01(c272818m22, C0RG.A0Y, "combinedThreadPool", iIntValue);
                                C272818m.A01(c272818m22, C0RG.A0j, "analyticsLogger", iIntValue);
                                ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(iIntValue, (short) 2, j, TimeUnit.MILLISECONDS);
                                C02M.A00(-1623019522);
                            } catch (Throwable th) {
                                C02M.A00(529763464);
                                throw th;
                            }
                        }
                    });
                }
            });
        }
    }

    public static final void A01(C272818m c272818m, Integer num, String str, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c272818m.A04.A00.get();
        String strA0Z = AbstractC10760Rg.A0Z(str, "InjectedTooEarly");
        EarlyInjectionReporterImpl earlyInjectionReporterImpl = (EarlyInjectionReporterImpl) c272818m.A02.A00.get();
        C24750yX.A0G(num, 0);
        lightweightQuickPerformanceLogger.markerAnnotate(i, strA0Z, earlyInjectionReporterImpl.A01.get(num.intValue()));
    }

    @Override // p000X.C0MI
    public void Cey() {
        if (this.A06.getAndSet(true)) {
            return;
        }
        A00(this);
    }
}
