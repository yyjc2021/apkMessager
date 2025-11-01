package p000X;

import android.os.Process;
import android.os.SystemClock;

/* renamed from: X.0dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14310dO {
    public static final C14310dO A04 = new C14310dO();
    public volatile Boolean A01;
    public volatile boolean A03;
    public volatile long A02 = -1;
    public volatile int A00 = -1;

    public static final boolean A00(C14310dO c14310dO) {
        boolean z = false;
        try {
            Object obj = AbstractC17930lJ.A00(AbstractC10760Rg.A0i("/proc/", "/cgroup", Process.myPid())).first;
            if (obj != null) {
                String str = (String) obj;
                if (str == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                if (AbstractC18130li.A0V(str, "/bg_non_interactive", false) || AbstractC18130li.A0V(str, "/background", false)) {
                    z = true;
                }
            }
        } catch (RuntimeException unused) {
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        c14310dO.A03 = z;
        c14310dO.A02 = jUptimeMillis;
        return z;
    }

    public final boolean A01() {
        long j = this.A02;
        return (j == -1 || SystemClock.uptimeMillis() - j >= 500) ? A00(this) : this.A03;
    }
}
