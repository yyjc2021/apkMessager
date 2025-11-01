package p000X;

import android.os.PowerManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0HT */
/* loaded from: classes.dex */
public abstract class C0HT {
    public static void A02(PowerManager.WakeLock wakeLock) {
        wakeLock.setReferenceCounted(false);
        C0HR c0hr = C0HQ.A00;
        synchronized (c0hr) {
            if (c0hr.A04) {
                C0HS c0hs = (C0HS) c0hr.A07.get(wakeLock);
                if (c0hs == null) {
                    AbstractC09940Nm.A00("WakeLockMetricsCollector", "Unknown wakelock modified", null);
                } else {
                    c0hs.A06 = false;
                }
            }
        }
    }

    @NeverInline
    public static void A00(PowerManager.WakeLock wakeLock) {
        wakeLock.acquire();
        C0HQ.A01(wakeLock, -1L);
    }

    public static void A01(PowerManager.WakeLock wakeLock) {
        wakeLock.release();
        C0HQ.A00(wakeLock);
    }
}
