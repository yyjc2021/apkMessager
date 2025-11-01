package p000X;

import java.io.Serializable;
import java.util.Map;

/* renamed from: X.3Vm */
/* loaded from: classes2.dex */
public final class C72623Vm implements Serializable {
    public static final long serialVersionUID = 1;
    public long capacity;
    public int concurrencyLevel;
    public Map data;

    public Object readResolve() {
        long j = this.capacity;
        boolean zA1S = C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1)));
        int i = ConcurrentMapC38041kn.A04;
        if (!zA1S) {
            throw new IllegalArgumentException();
        }
        if (j < 0) {
            throw new IllegalStateException();
        }
        ConcurrentMapC38041kn concurrentMapC38041kn = new ConcurrentMapC38041kn(j, 16, 16);
        concurrentMapC38041kn.putAll(this.data);
        return concurrentMapC38041kn;
    }
}
