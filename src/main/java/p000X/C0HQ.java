package p000X;

import android.os.PowerManager;
import android.os.SystemClock;

/* renamed from: X.0HQ */
/* loaded from: classes.dex */
public abstract class C0HQ {
    public static final C0HR A00 = new C0HR();

    public static final void A00(PowerManager.WakeLock wakeLock) {
        C0HR c0hr = A00;
        synchronized (c0hr) {
            if (c0hr.A04) {
                C0HR.A00(c0hr);
                C0HS c0hs = (C0HS) c0hr.A07.get(wakeLock);
                if (c0hs == null) {
                    AbstractC09940Nm.A00("WakeLockMetricsCollector", "Unknown wakelock modified", null);
                } else if (C0HS.A00(c0hs, SystemClock.uptimeMillis())) {
                    int i = c0hr.A00 - 1;
                    c0hr.A00 = i;
                    if (i == 0) {
                        c0hr.A03 += c0hs.A03 - c0hr.A02;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0038 A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #0 {, blocks: (B:60:0x0003, B:62:0x0007, B:64:0x0014, B:65:0x001d, B:67:0x0027, B:68:0x002a, B:70:0x002e, B:74:0x0038, B:76:0x003c, B:78:0x0045, B:79:0x004b), top: B:83:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(PowerManager.WakeLock wakeLock, long j) {
        C0HR c0hr = A00;
        synchronized (c0hr) {
            if (c0hr.A04) {
                C0HR.A00(c0hr);
                C0HS c0hs = (C0HS) c0hr.A07.get(wakeLock);
                if (c0hs == null) {
                    AbstractC09940Nm.A00("WakeLockMetricsCollector", "Unknown wakelock modified", null);
                } else {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (j >= 0) {
                        c0hs.A04 = j + jUptimeMillis;
                    }
                    if (c0hs.A06) {
                        int i = c0hs.A00;
                        c0hs.A00 = i + 1;
                        if (i == 0) {
                            if (!c0hs.A05) {
                                c0hs.A01 = jUptimeMillis;
                                c0hs.A05 = true;
                                int i2 = c0hr.A00;
                                if (i2 == 0) {
                                    c0hr.A02 = SystemClock.uptimeMillis();
                                }
                                c0hr.A01++;
                                c0hr.A00 = i2 + 1;
                            }
                        }
                    }
                }
            }
        }
    }

    public static final void A02(PowerManager.WakeLock wakeLock, String str) {
        C0HR c0hr = A00;
        if (str == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        synchronized (c0hr) {
            if (c0hr.A04) {
                C0HS c0hs = new C0HS(wakeLock, str);
                c0hr.A07.put(wakeLock, c0hs);
                c0hr.A06.add(c0hs);
            }
        }
    }
}
