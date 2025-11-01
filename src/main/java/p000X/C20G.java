package p000X;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.20G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20G {
    public final int A02;
    public final AtomicInteger A01 = new AtomicInteger(1);
    public final HashMap A00 = new HashMap();

    public C20G(int i) {
        this.A02 = i;
    }

    public final long A00(String str, int i) {
        int iIntValue;
        synchronized (this) {
            HashMap map = this.A00;
            Object objValueOf = map.get(str);
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.A01.getAndIncrement());
                map.put(str, objValueOf);
            }
            iIntValue = ((Number) objValueOf).intValue();
        }
        return (i << 32) | iIntValue | (this.A02 << 35);
    }
}
