package p000X;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.1DV, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class C1DV {
    public static /* synthetic */ boolean A00(Object obj, Object obj2, AtomicReferenceArray atomicReferenceArray, int i) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
