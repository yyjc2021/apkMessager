package p000X;

import java.util.WeakHashMap;

/* renamed from: X.0Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09650Lw extends C0KV {
    public final WeakHashMap A00 = new WeakHashMap();

    public abstract Object A06(C0Mj c0Mj);

    public synchronized Object A07(C0Mj c0Mj) {
        Object objA06;
        WeakHashMap weakHashMap = this.A00;
        if (weakHashMap.containsKey(c0Mj)) {
            objA06 = weakHashMap.get(c0Mj);
        } else {
            objA06 = A06(c0Mj);
            weakHashMap.put(c0Mj, objA06);
        }
        return objA06;
    }
}
