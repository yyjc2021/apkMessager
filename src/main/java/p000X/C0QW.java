package p000X;

import java.util.Iterator;

/* renamed from: X.0QW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QW implements Iterator, C0SI {
    public int A00;
    public final Iterator A01;

    public C0QW(Iterator it) {
        C24750yX.A0G(it, 1);
        this.A01 = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A00;
        this.A00 = i + 1;
        if (i >= 0) {
            return new C0BU(i, this.A01.next());
        }
        AbstractC16250gj.A1L();
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
