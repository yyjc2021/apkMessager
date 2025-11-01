package p000X;

import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.00P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00P {
    public final int A00;
    public final long A01 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    public C00P(String str, String str2, int i, boolean z) {
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
        this.A04 = z;
        this.A05 = Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
