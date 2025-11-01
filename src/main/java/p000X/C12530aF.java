package p000X;

import java.util.Enumeration;
import java.util.Iterator;

/* renamed from: X.0aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12530aF implements Iterator, C0SI {
    public final /* synthetic */ Enumeration A00;

    public C12530aF(Enumeration enumeration) {
        this.A00 = enumeration;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00.hasMoreElements();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.A00.nextElement();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
