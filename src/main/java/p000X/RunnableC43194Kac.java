package p000X;

import android.os.SystemClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Kac, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43194Kac implements Runnable {
    public static final String __redex_internal_original_name = "FBNTRecentActivityTracker";
    public String A01;
    public String A02;
    public final InterfaceC90164Io A04;
    public final C40788JSi A05;
    public final C0M4 A03 = AbstractC36436HSr.A0X();
    public final C0M4 A06 = AbstractC93744aC.A0G();
    public final C0M4 A07 = C271818c.A00(16940);
    public final C0M4 A08 = C271818c.A00(16429);
    public final AtomicReference A09 = new AtomicReference();
    public int A00 = 1;

    public RunnableC43194Kac() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A04 = interfaceC90164IoA08;
        if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac5(36310770218894695L, false)) {
            this.A05 = new C40788JSi();
        }
    }

    public static void A00(RunnableC43194Kac runnableC43194Kac) {
        ScheduledFuture scheduledFuture;
        C40788JSi c40788JSi = runnableC43194Kac.A05;
        if (c40788JSi != null) {
            synchronized (runnableC43194Kac) {
                C40769JRo c40769JRo = (C40769JRo) runnableC43194Kac.A09.getAndSet(null);
                if (c40769JRo != null && (scheduledFuture = c40769JRo.A01) != null) {
                    scheduledFuture.cancel(false);
                }
            }
            StringBuilder sb = new StringBuilder(512);
            synchronized (c40788JSi) {
                J4R j4r = c40788JSi.A01;
                if (j4r != null) {
                    sb.append(j4r.A00);
                    sb.append(',');
                    String str = j4r.A02;
                    if (str != null) {
                        sb.append(str);
                    }
                    sb.append(',');
                    sb.append(j4r.A01);
                }
                c40788JSi.A03 = false;
                long jA00 = C19510oB.A00();
                if (jA00 >= 0) {
                    jA00 = SystemClock.uptimeMillis() - jA00;
                }
                c40788JSi.A00 = jA00;
            }
            String string = sb.toString();
            C18N.A0I(runnableC43194Kac.A06).Ck2();
            C19510oB.A06(C19620oN.A01("nt_context"), string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:10:0x0017, B:12:0x0020, B:15:0x0028, B:31:0x0070, B:17:0x002c, B:19:0x0033, B:20:0x0037, B:25:0x0055, B:28:0x005c, B:30:0x0060, B:33:0x0072, B:23:0x004e), top: B:39:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:10:0x0017, B:12:0x0020, B:15:0x0028, B:31:0x0070, B:17:0x002c, B:19:0x0033, B:20:0x0037, B:25:0x0055, B:28:0x005c, B:30:0x0060, B:33:0x0072, B:23:0x004e), top: B:39:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:10:0x0017, B:12:0x0020, B:15:0x0028, B:31:0x0070, B:17:0x002c, B:19:0x0033, B:20:0x0037, B:25:0x0055, B:28:0x005c, B:30:0x0060, B:33:0x0072, B:23:0x004e), top: B:39:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(RunnableC43194Kac runnableC43194Kac, long j, boolean z) {
        C40769JRo c40769JRo;
        long jUptimeMillis;
        AtomicReference atomicReference = runnableC43194Kac.A09;
        C40769JRo c40769JRo2 = (C40769JRo) atomicReference.get();
        if (c40769JRo2 == null || j < c40769JRo2.A00 || (z && !c40769JRo2.A02)) {
            synchronized (runnableC43194Kac) {
                C40769JRo c40769JRo3 = (C40769JRo) atomicReference.getAndSet(null);
                if (c40769JRo3 == null) {
                    c40769JRo = new C40769JRo();
                    c40769JRo.A00 = j;
                    c40769JRo.A02 = z;
                    atomicReference.set(c40769JRo);
                    long jA00 = C19510oB.A00();
                    jUptimeMillis = j - (jA00 >= 0 ? jA00 : SystemClock.uptimeMillis() - jA00);
                    if (jUptimeMillis < 0) {
                        jUptimeMillis = 0;
                    }
                    if (c40769JRo.A02) {
                        c40769JRo.A01 = ((ScheduledExecutorService) runnableC43194Kac.A08.get()).schedule(runnableC43194Kac, jUptimeMillis, TimeUnit.MILLISECONDS);
                    } else {
                        c40769JRo.A01 = ((ScheduledExecutorService) runnableC43194Kac.A07.get()).schedule(runnableC43194Kac, jUptimeMillis, TimeUnit.MILLISECONDS);
                    }
                } else if (j < c40769JRo3.A00 || (z && !c40769JRo3.A02)) {
                    atomicReference.set(null);
                    ScheduledFuture scheduledFuture = c40769JRo3.A01;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    c40769JRo = new C40769JRo();
                    c40769JRo.A00 = j;
                    c40769JRo.A02 = z;
                    atomicReference.set(c40769JRo);
                    long jA002 = C19510oB.A00();
                    jUptimeMillis = j - (jA002 >= 0 ? jA002 : SystemClock.uptimeMillis() - jA002);
                    if (jUptimeMillis < 0) {
                    }
                    if (c40769JRo.A02) {
                    }
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        A00(this);
    }
}
