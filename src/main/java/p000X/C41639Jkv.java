package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jkv */
/* loaded from: classes8.dex */
public final class C41639Jkv {
    public final JYA A00;
    public final JRH A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04 = AbstractC93734aB.A0b();
    public final C273418w A05;
    public final boolean A06;
    public final AtomicInteger A07;
    public final AtomicInteger A08;
    public final AtomicInteger A09;
    public final AtomicInteger A0A;
    public final AtomicInteger A0B;
    public final AtomicInteger A0C;
    public final AtomicInteger A0D;
    public volatile long A0E;

    public C41639Jkv() {
        C273418w c273418wA0L = AbstractC165607oQ.A0L();
        this.A05 = c273418wA0L;
        this.A02 = AbstractC93734aB.A0d();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C273418w.A0D(c273418wA0L);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        JRH jrh = new JRH();
        jrh.A01 = lightweightQuickPerformanceLogger;
        jrh.A00 = AbstractC08010Dg.A01.A05(Integer.MAX_VALUE);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = jrh;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(this.A02);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A05);
        C24750yX.A0J(interfaceC17960lN, quickPerformanceLoggerA0C);
        JYA jya = new JYA();
        jya.A04 = quickPerformanceLoggerA0C;
        jya.A02 = null;
        Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
        jya.A05 = mapSynchronizedMap;
        jya.A01 = 1012343311;
        jya.A03 = interfaceC17960lN;
        Number numberA0m = C18N.A0m(1012343311, mapSynchronizedMap);
        int iIntValue = numberA0m != null ? numberA0m.intValue() + 1 : 1;
        C18N.A1N(1012343311, mapSynchronizedMap, iIntValue);
        jya.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jya;
        this.A03 = C273518x.A00(115330);
        this.A0E = -1L;
        this.A07 = new AtomicInteger();
        this.A0D = new AtomicInteger();
        this.A0C = new AtomicInteger();
        this.A09 = new AtomicInteger();
        this.A0A = new AtomicInteger();
        this.A08 = new AtomicInteger();
        this.A0B = new AtomicInteger();
        ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(this.A04)).AxI(36595934565632879L);
        ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(this.A04)).AxI(36595934565698416L);
        this.A06 = C18N.A1X(AbstractC93744aC.A0L(this.A04), 36314459589059030L);
    }

    public static final void A00(C41639Jkv c41639Jkv) {
        C273418w.A0C(c41639Jkv.A05).markerAnnotate(594094608, "time_since_last_tail_fetch_start", c41639Jkv.A0E != -1 ? C273418w.A00(c41639Jkv.A02) - c41639Jkv.A0E : -1L);
    }
}
