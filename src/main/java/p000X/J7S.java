package p000X;

import android.util.LongSparseArray;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes8.dex */
public final class J7S {
    public LongSparseArray A00;
    public Object A01;
    public Map A02;
    public Map A03;

    @NeverInline
    public C40197J4l A00(long j) {
        C40197J4l c40197J4l;
        synchronized (this.A01) {
            Object obj = this.A00.get(j);
            c40197J4l = obj instanceof C40197J4l ? (C40197J4l) obj : null;
        }
        return c40197J4l;
    }
}
