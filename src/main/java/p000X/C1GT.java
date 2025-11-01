package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1GT, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class C1GT {
    public static /* synthetic */ boolean A00(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
