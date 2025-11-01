package p000X;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0De */
/* loaded from: classes.dex */
public final class C07990De implements C0MR {
    public final AtomicReference A00;

    @Override // p000X.C0MR
    public Iterator iterator() {
        C0MR c0mr = (C0MR) this.A00.getAndSet(null);
        if (c0mr != null) {
            return c0mr.iterator();
        }
        throw AnonymousClass001.A0P("This sequence can be consumed only once.");
    }

    public C07990De(C0MR c0mr) {
        this.A00 = new AtomicReference(c0mr);
    }
}
