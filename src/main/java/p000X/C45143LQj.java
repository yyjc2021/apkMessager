package p000X;

import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.LQj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45143LQj extends AbstractC48998Nek {
    public static final AtomicBoolean A08 = AbstractC93744aC.A10();
    public final InterfaceC12750aj A07 = C271818c.A00(131086);
    public final C0M4 A03 = C271818c.A00(114759);
    public final Set A06 = C272118f.A02(96);
    public final C0M4 A00 = C271818c.A00(65630);
    public final C0M4 A02 = C271818c.A00(164052);
    public final C0M4 A04 = C271818c.A00(16489);
    public final C0M4 A01 = C271918d.A00(68925);
    public final C0M4 A05 = C271818c.A00(131128);

    @Override // p000X.InterfaceC50549OYa
    public void A83(AnonymousClass473 anonymousClass473) throws ExecutionException, InterruptedException, TimeoutException {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U;
        String strA0X;
        String str;
        AtomicBoolean atomicBoolean = A08;
        if (!atomicBoolean.get()) {
            ((MobileConfigInit) this.A04.get()).setGlobalContextOnEnterSession(false);
            C0M4 c0m4 = this.A05;
            C18N.A0U(c0m4).markerStart(13631504);
            this.A01.get();
            Future<?> futureSubmit = ((ExecutorService) C272118f.A01(16423)).submit(new RunnableC50077OBp(this, anonymousClass473));
            try {
                boolean zA00 = AbstractC28171Cy.A00();
                int i = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                if (zA00) {
                    i = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
                }
                futureSubmit.get(i + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m4);
                strA0X = AnonymousClass001.A0X(e);
                str = "interrupted exception";
                lightweightQuickPerformanceLoggerA0U.markerAnnotate(13631504, str, strA0X);
                C18N.A0U(c0m4).markerEnd(13631504, (short) 3);
            } catch (ExecutionException e2) {
                lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m4);
                strA0X = AnonymousClass001.A0X(e2);
                str = "execution exception";
                lightweightQuickPerformanceLoggerA0U.markerAnnotate(13631504, str, strA0X);
                C18N.A0U(c0m4).markerEnd(13631504, (short) 3);
            } catch (TimeoutException unused) {
                C18N.A0U(c0m4).markerAnnotate(13631504, "timeout", true);
                C18N.A0U(c0m4).markerPoint(13631504, "timeout");
            }
        }
        atomicBoolean.set(false);
    }

    @Override // p000X.InterfaceC50549OYa
    public void AB9(AnonymousClass473 anonymousClass473) {
    }

    @Override // p000X.InterfaceC50549OYa
    public String AvF() {
        return "MobileConfigPersistentComponent";
    }
}
