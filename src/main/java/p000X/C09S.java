package p000X;

import java.util.Iterator;

/* renamed from: X.09S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09S implements Iterator, C0SI {
    public final Iterator A00;
    public final /* synthetic */ C09P A01;

    public C09S(C09P c09p) {
        this.A01 = c09p;
        this.A00 = c09p.A01.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.A01.A00.invoke(this.A00.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
