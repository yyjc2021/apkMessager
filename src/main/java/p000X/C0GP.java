package p000X;

import java.util.Iterator;

/* renamed from: X.0GP */
/* loaded from: classes.dex */
public final class C0GP extends AbstractC266015v implements Iterator, C0SI {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        C0GK c0gk = this.A03;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            A00();
        }
        int i = this.A01;
        if (i >= c0gk.length) {
            throw AnonymousClass001.A14();
        }
        this.A01 = i + 1;
        this.A02 = i;
        C0GQ c0gq = new C0GQ(c0gk, i);
        A01();
        return c0gq;
    }
}
