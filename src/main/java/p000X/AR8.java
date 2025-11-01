package p000X;

import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AR8 implements Runnable {
    public static final String __redex_internal_original_name = "ScrollPerfOptimizations$Companion$maybeFreeMemAfterScroll$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;

    @NeverInline
    public AR8(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (SystemClock.uptimeMillis() - AbstractC1721181q.A02 <= this.A00 || Runtime.getRuntime().freeMemory() >= this.A01 * 1000000) {
            return;
        }
        Runtime.getRuntime().gc();
        AbstractC1721181q.A02 = SystemClock.uptimeMillis();
    }
}
