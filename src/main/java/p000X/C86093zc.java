package p000X;

import android.app.ActivityManager;
import android.os.DeadObjectException;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C86093zc {
    public final ActivityManager A00;

    public C86093zc(ActivityManager activityManager) {
        this.A00 = activityManager;
    }

    @NeverInline
    public final C5GT A00() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            try {
                this.A00.getMemoryInfo(memoryInfo);
            } catch (Exception e) {
                if (!(e instanceof DeadObjectException)) {
                    throw e;
                }
            }
            return new C5GT(memoryInfo, memoryInfo.totalMem);
        } catch (Throwable unused) {
            return new C5GT(memoryInfo, memoryInfo.totalMem);
        }
    }
}
