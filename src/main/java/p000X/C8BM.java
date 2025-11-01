package p000X;

import android.os.Process;
import android.os.SystemClock;
import com.facebook.common.dextricks.stats.ClassLoadingStats;

/* renamed from: X.8BM */
/* loaded from: classes5.dex */
public final class C8BM {
    public C8Qj A00;
    public final C273418w A01 = C273518x.A00(16494);

    public static final C8Qj A00() {
        Runtime runtime = Runtime.getRuntime();
        return new C8Qj(ClassLoadingStats.A00().A01().A00, SystemClock.currentThreadTimeMillis(), runtime.totalMemory() - runtime.freeMemory(), Process.getElapsedCpuTime());
    }
}
