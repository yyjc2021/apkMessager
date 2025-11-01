package p000X;

import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import java.lang.ref.PhantomReference;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0M9 */
/* loaded from: classes.dex */
public abstract class C0M9 extends PhantomReference {
    public C0M9 next;
    public C0M9 previous;

    public abstract void destruct();

    public C0M9(Object obj) {
        AtomicReference atomicReference;
        C0M9 c0m9;
        super(obj, C00d.A02);
        C053800e c053800e = C00d.A01;
        do {
            atomicReference = c053800e.A00;
            c0m9 = (C0M9) atomicReference.get();
            this.next = c0m9;
        } while (!AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, c0m9, this));
    }

    public C0M9() {
        super(null, C00d.A02);
    }
}
