package p000X;

import android.os.SystemClock;
import java.util.Map;

/* renamed from: X.0um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23250um {
    public final Map A01 = AnonymousClass001.A0w();
    public final Object A00 = AnonymousClass001.A0S();

    public boolean A00(String str) throws InterruptedException {
        Map map;
        Long l;
        Object obj = this.A00;
        synchronized (obj) {
            map = this.A01;
            l = (Long) map.get(str);
        }
        if (l == null) {
            l = 0L;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jLongValue = l.longValue();
        if (jLongValue == 0) {
            synchronized (obj) {
                AnonymousClass001.A1B(str, jUptimeMillis, map);
            }
        }
        if (jLongValue > jUptimeMillis) {
            return true;
        }
        if (jUptimeMillis - jLongValue >= 3000) {
            return false;
        }
        long j = (jLongValue + 3000) - jUptimeMillis;
        synchronized (obj) {
            AnonymousClass001.A1B(str, jUptimeMillis + j, map);
        }
        try {
            Thread.sleep(j);
            return false;
        } catch (InterruptedException e) {
            AbstractC23000uN.A00().C3q("ReportSenderTrickler", e, null);
            return false;
        }
    }
}
