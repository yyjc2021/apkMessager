package p000X;

import com.facebook.quicklog.QPLConfigurationNativeBridge;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quicklog.xplat.QPLXplatInitializerImpl;
import com.facebook.xanalytics.XAnalyticsHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.locks.Lock;

/* renamed from: X.1Gd */
/* loaded from: classes2.dex */
public final class C28761Gd {
    public InterfaceC872944g A00;
    public QuickPerformanceLoggerGKs A01;
    public C04f A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public InterfaceC12750aj A05;
    public InterfaceC12750aj A06;
    public InterfaceC12750aj A07;
    public InterfaceC12750aj A08;
    public InterfaceC12750aj A09;
    public InterfaceC12750aj A0A;
    public InterfaceC12750aj A0B;

    @NeverInline
    public static void A00(C28761Gd c28761Gd, String str, Throwable th) {
        C18960nH.A0H("QuickPerformanceLoggerModule", str, th);
        ((C1RQ) c28761Gd.A06.get()).A00(th);
    }

    public void A01() {
        try {
            InterfaceC872944g interfaceC872944g = this.A00;
            if (interfaceC872944g == null) {
                throw AnonymousClass001.A0P("setDependencies should be called prior to this method");
            }
            interfaceC872944g.DFn();
            QuickPerformanceLoggerProvider.A00 = interfaceC872944g;
        } catch (Throwable th) {
            A00(this, "QPL failed to transit to early stage", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        boolean z;
        try {
            QPLConfigurationNativeBridge.mQPLConfiguration = (C0L7) this.A09.get();
            AbstractC28911Gu.A00 = (AnonymousClass444) this.A07.get();
            InterfaceC872944g interfaceC872944g = this.A00;
            if (interfaceC872944g == null) {
                throw AnonymousClass001.A0P("setDependencies should be called prior to this method");
            }
            C04f c04f = this.A02;
            InterfaceC12750aj interfaceC12750aj = this.A05;
            InterfaceC12750aj interfaceC12750aj2 = this.A04;
            InterfaceC12750aj interfaceC12750aj3 = this.A08;
            if (c04f != null) {
                if (interfaceC12750aj3 != null) {
                    c04f.A01 = interfaceC12750aj3;
                }
                if (interfaceC12750aj != null) {
                    InterfaceC09760Mm interfaceC09760Mm = (InterfaceC09760Mm) interfaceC12750aj.get();
                    C0K3 c0k3 = interfaceC12750aj2 == null ? null : (C0K3) interfaceC12750aj2.get();
                    C05S c05s = (C05S) interfaceC09760Mm;
                    Lock lock = c04f.A05;
                    lock.lock();
                    try {
                        if (c04f.A00 != null) {
                            c05s.BU5(c04f.A00, String.valueOf(c04f.A04.size()));
                        }
                        c04f.A04.put(c05s, interfaceC872944g);
                        C060204i[] c060204iArr = c04f.A02;
                        if (c060204iArr != null) {
                            c04f.A02 = null;
                            if (c0k3 != null) {
                                c0k3.execute(new Runnable() { // from class: X.05m
                                    public static final String __redex_internal_original_name = "QPLCrashResilienceControllerImpl$$ExternalSyntheticLambda3";
                                    public final /* synthetic */ C060204i[] A01;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c04f.A02(c060204iArr);
                                    }

                                    public /* synthetic */ RunnableC063005m(C060204i[] c060204iArr2) {
                                        c060204iArr = c060204iArr2;
                                    }
                                });
                            } else {
                                c04f.A02(c060204iArr2);
                            }
                        }
                        lock.unlock();
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                }
            }
            interfaceC872944g.DFo();
            QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = this.A01;
            if (quickPerformanceLoggerGKs != null) {
                z = quickPerformanceLoggerGKs.shouldDelayXplatQPL();
            }
            try {
                RunnableC31031Qw runnableC31031Qw = new Runnable() { // from class: X.1Qw
                    public static final String __redex_internal_original_name = "QPLLifecycleControllerImpl$$ExternalSyntheticLambda0";
                    public final /* synthetic */ QuickPerformanceLoggerGKs A00;
                    public final /* synthetic */ C28761Gd A01;

                    public /* synthetic */ RunnableC31031Qw(QuickPerformanceLoggerGKs quickPerformanceLoggerGKs2, C28761Gd this) {
                        c28761Gd = this;
                        quickPerformanceLoggerGKs = quickPerformanceLoggerGKs2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C28761Gd c28761Gd = c28761Gd;
                        QuickPerformanceLoggerGKs quickPerformanceLoggerGKs2 = quickPerformanceLoggerGKs;
                        c28761Gd.A0B.get();
                        InterfaceC873644t interfaceC873644t = (InterfaceC873644t) c28761Gd.A0A.get();
                        C24750yX.A0G(interfaceC873644t, 0);
                        XAnalyticsHolder xAnalyticsHolderBP9 = interfaceC873644t.BP9();
                        if (xAnalyticsHolderBP9 != null) {
                            if (QuickPerformanceLoggerProvider.getQPLInstance() == null) {
                                throw new C74423b8("Call QuickPerformanceLoggerProvider.setQuickPerformanceLogger(qplInstance) before calling QPLXplatInitializer.initialize(xAnalytixAnalyticsProvider)");
                            }
                            C24750yX.A0C(xAnalyticsHolderBP9);
                            QPLXplatInitializerImpl.setupNativeQPLWithXAnalyticsHolder(xAnalyticsHolderBP9);
                            QPLXplatInitializerImpl.setReleaseFlagsNative(quickPerformanceLoggerGKs2);
                        }
                    }
                };
                if (z) {
                    InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) this.A03.get();
                    Integer num = C0RG.A01;
                    interfaceC88614Az.DDo(num, num, runnableC31031Qw, "QPL Xplat init");
                } else {
                    runnableC31031Qw.run();
                }
                C1R0.A00 = interfaceC872944g;
                C18960nH.A0O("QuickPerformanceLoggerModule", "Provided QPL: %d", Integer.valueOf(interfaceC872944g.hashCode()));
            } catch (Throwable th2) {
                A00(this, "Failed to complete QPL injection. Some features might not work", th2);
            }
        } catch (Throwable th3) {
            A00(this, "QPL failed to transit to mature stage", th3);
        }
    }

    public void A03() {
        try {
            InterfaceC872944g interfaceC872944g = this.A00;
            if (interfaceC872944g == null) {
                throw AnonymousClass001.A0P("setDependencies should be called prior to this method");
            }
            interfaceC872944g.DFp();
        } catch (Throwable th) {
            A00(this, "QPL failed to transit to warm stage", th);
        }
    }
}
