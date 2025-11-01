package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public abstract class QVD {
    public static final long A00 = (long) (Math.pow(10.0d, 6.0d) / 30.0d);
    public static final long A01 = TimeUnit.MILLISECONDS.toMicros(100);

    public static final long A00(int i, long j, boolean z) {
        return z ? j - 1 : i > 0 ? (long) (Math.pow(10.0d, 6.0d) / i) : A00;
    }
}
