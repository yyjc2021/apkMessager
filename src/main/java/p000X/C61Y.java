package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.61Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61Y {
    public final WeakReference A00;

    public C61Y(C5O2 c5o2) {
        this.A00 = new WeakReference(c5o2);
    }

    public void A00(Object obj) {
        C5O2 c5o2 = (C5O2) this.A00.get();
        if (c5o2 == null || C24750yX.areEqual(c5o2.A02.getAndSet(obj), obj)) {
            return;
        }
        c5o2.A09(new C61Z(obj));
    }
}
