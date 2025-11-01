package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19250nl implements Iterator, C0SI {
    public int A00;
    public final Iterator A01;
    public final /* synthetic */ C19230ni A02;

    public C19250nl(C19230ni c19230ni) {
        this.A02 = c19230ni;
        this.A01 = c19230ni.A01.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Function2 function2 = this.A02.A00;
        int i = this.A00;
        this.A00 = i + 1;
        if (i >= 0) {
            return function2.invoke(Integer.valueOf(i), this.A01.next());
        }
        AbstractC16250gj.A1L();
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
