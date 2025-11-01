package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.0HR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HR extends C0Kd {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public final WeakHashMap A07 = new WeakHashMap();
    public final C0SJ A05 = new C0SJ(0);
    public final ArrayList A06 = new ArrayList();
    public boolean A04 = true;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r14v0 X.0HR) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A00(C0HR c0hr) {
        boolean zA00;
        boolean z;
        synchronized (c0hr) {
            Iterator it = c0hr.A06.iterator();
            int i = 0;
            long j = -1;
            while (it.hasNext()) {
                C0HS c0hs = (C0HS) it.next();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j2 = c0hs.A04;
                boolean zA002 = jUptimeMillis >= j2 ? C0HS.A00(c0hs, j2) : false;
                if (c0hs.A05 && c0hs.A08.get() == null) {
                    AbstractC09940Nm.A00("WakeLockMetricsCollector", AbstractC10760Rg.A0k("The wakelock ", c0hs.A07, " was garbage collected before being released."), null);
                    zA00 = C0HS.A00(c0hs, SystemClock.uptimeMillis());
                } else {
                    zA00 = false;
                }
                if (!zA002) {
                    z = zA00;
                }
                if (c0hs.A05) {
                    i++;
                } else if (z) {
                    long j3 = c0hs.A03;
                    if (j3 > j) {
                        j = j3;
                    }
                }
                if (c0hs.A08.get() == null) {
                    C0SJ c0sj = c0hr.A05;
                    String str = c0hs.A07;
                    Long l = (Long) c0sj.get(str);
                    c0sj.put(str, Long.valueOf((l == null ? 0L : l.longValue()) + c0hs.A02 + (c0hs.A05 ? SystemClock.uptimeMillis() - c0hs.A01 : 0L)));
                    it.remove();
                }
            }
            if (c0hr.A00 != 0 && i == 0) {
                c0hr.A03 += j - c0hr.A02;
            }
            c0hr.A00 = i;
        }
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        C0J4 c0j4;
        synchronized (this) {
            c0j4 = new C0J4();
        }
        return c0j4;
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c0j4);
            if (!this.A04) {
                return false;
            }
            A00(this);
            c0j4.acquiredCount = this.A01;
            c0j4.heldTimeMs = this.A03 + (this.A00 > 0 ? SystemClock.uptimeMillis() - this.A02 : 0L);
            if (c0j4.isAttributionEnabled) {
                c0j4.tagTimeMs.clear();
                ArrayList arrayList = this.A06;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    C0HS c0hs = (C0HS) arrayList.get(i);
                    long jUptimeMillis = c0hs.A02 + (c0hs.A05 ? SystemClock.uptimeMillis() - c0hs.A01 : 0L);
                    String str = c0hs.A07;
                    Long l = (Long) c0j4.tagTimeMs.get(str);
                    c0j4.tagTimeMs.put(str, Long.valueOf((l == null ? 0L : l.longValue()) + jUptimeMillis));
                }
                C0SJ c0sj = this.A05;
                int size2 = c0sj.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str2 = (String) c0sj.A04(i2);
                    Long l2 = (Long) c0j4.tagTimeMs.get(str2);
                    c0j4.tagTimeMs.put(str2, Long.valueOf((l2 == null ? 0L : l2.longValue()) + ((Long) c0sj.A06(i2)).longValue()));
                }
            }
            return true;
        }
    }
}
