package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.PerformanceHintManager;
import java.util.concurrent.TimeUnit;

/* renamed from: X.7b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158007b3 {
    public static Handler A00;
    public static HandlerThread A01;
    public static final C158007b3 A02 = new C158007b3();

    public static final void A00(Context context, int i, long j) {
        if (Build.VERSION.SDK_INT >= 31) {
            PerformanceHintManager performanceHintManager = (PerformanceHintManager) context.getSystemService(PerformanceHintManager.class);
            long jConvert = TimeUnit.NANOSECONDS.convert(j, TimeUnit.SECONDS);
            if (performanceHintManager != null) {
                performanceHintManager.createHintSession(new int[]{i}, jConvert);
            }
        }
    }
}
