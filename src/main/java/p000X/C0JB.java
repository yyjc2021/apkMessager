package p000X;

import android.os.Debug;
import android.system.Os;
import android.system.OsConstants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0JB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JB extends C0Kd {
    public long A00;
    public boolean A01;
    public final ThreadLocal A02 = new ThreadLocal();
    public final AtomicLong A03 = new AtomicLong();

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0JA();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        synchronized (this) {
            C24750yX.A0G(c0ja, 0);
            if (!this.A01) {
                return false;
            }
            c0ja.sequenceNumber = this.A03.incrementAndGet();
            c0ja.javaHeapMaxSizeKb = Runtime.getRuntime().maxMemory() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            c0ja.javaHeapAllocatedKb = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            c0ja.nativeHeapSizeKb = Debug.getNativeHeapSize() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            c0ja.nativeHeapAllocatedKb = Debug.getNativeHeapAllocatedSize() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            c0ja.vmSizeKb = -1L;
            c0ja.vmRssKb = -1L;
            try {
                ThreadLocal threadLocal = this.A02;
                C10080Oe c10080Oe = (C10080Oe) threadLocal.get();
                if (c10080Oe == null) {
                    c10080Oe = new C10080Oe("/proc/self/statm");
                    threadLocal.set(c10080Oe);
                }
                c10080Oe.A04();
                if (c10080Oe.A02) {
                    long jA03 = c10080Oe.A03();
                    long j = this.A00;
                    c10080Oe.A05();
                    c0ja.vmSizeKb = jA03 * j;
                    long jA032 = c10080Oe.A03() * j;
                    c10080Oe.A05();
                    c0ja.vmRssKb = jA032;
                }
            } catch (C14670dz e) {
                AbstractC09940Nm.A00("MemoryMetricsCollector", "Unable to parse memory (statm) field", e);
            }
            return true;
        }
    }

    public C0JB() {
        this.A00 = 4L;
        try {
            long jSysconf = Os.sysconf(OsConstants._SC_PAGESIZE);
            if (jSysconf > 0) {
                this.A00 = jSysconf / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            }
        } catch (Throwable unused) {
        }
    }
}
