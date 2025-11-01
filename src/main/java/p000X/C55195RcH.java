package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.RcH */
/* loaded from: classes10.dex */
public final class C55195RcH extends Thread {
    public static final String __redex_internal_original_name = "FOAMessagingPerformanceLoggerImplV2$ProcessingThread";
    public final /* synthetic */ RGt A00;

    public C55195RcH(RGt rGt) {
        this.A00 = rGt;
        setName("v2-logger-thread");
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        RGt rGt = this.A00;
        while (true) {
            try {
            } catch (InterruptedException unused) {
                AnonymousClass001.A16();
                return;
            } catch (Exception e) {
                rGt.logError(AbstractC10760Rg.A1C("Log operation failed: ", e));
            }
            if (rGt.A02.isInterrupted()) {
                throw new InterruptedException("Thread interrupted");
            }
            LinkedBlockingQueue linkedBlockingQueue = rGt.A04;
            C52487PoE c52487PoE = (C52487PoE) linkedBlockingQueue.take();
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = rGt.A00;
            C142236l4 c142236l4 = c52487PoE.A00;
            int i = c142236l4.A08.A00;
            int i2 = c142236l4.A06;
            if (lightweightQuickPerformanceLogger.isMarkerOn(i, i2, false) || c142236l4.A01 == EnumC142226l3.A03) {
                c52487PoE.A01.invoke();
                if (c142236l4.A01 == EnumC142226l3.A04 && !rGt.A00.isMarkerOn(i, i2, false)) {
                    Set set = rGt.A03;
                    set.remove(Integer.valueOf(i));
                    if (set.isEmpty()) {
                        rGt.A05.set(true);
                        linkedBlockingQueue.clear();
                        AbstractC56274RzQ abstractC56274RzQ = rGt.A01;
                        if (abstractC56274RzQ != null) {
                            abstractC56274RzQ.onRemoveLogger(i2);
                        }
                        rGt.A01 = null;
                        AnonymousClass001.A16();
                    }
                }
            }
        }
    }
}
