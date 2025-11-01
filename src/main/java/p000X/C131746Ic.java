package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131746Ic {
    public static final AtomicReference A01 = new AtomicReference(null);
    public AtomicBoolean A00 = new AtomicBoolean(false);

    @NeverInline
    public static C131746Ic A00() {
        AtomicReference atomicReference = A01;
        if (atomicReference.get() == null) {
            C1GT.A00(atomicReference, null, new C131746Ic());
        }
        return (C131746Ic) atomicReference.get();
    }
}
