package p000X;

import com.google.common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C59932no implements Iterator {
    public final Collection A00;
    public final Iterator A01;
    public final /* synthetic */ AbstractC50872Og9 A02;

    public C59932no(final AbstractC50872Og9 this$1) {
        this.A02 = this$1;
        Collection collection = this$1.A00;
        this.A00 = collection;
        this.A01 = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public static void A00(C59932no c59932no) {
        AbstractC50872Og9 abstractC50872Og9 = c59932no.A02;
        abstractC50872Og9.A01();
        if (abstractC50872Og9.A00 != c59932no.A00) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        A00(this);
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        A00(this);
        return this.A01.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.A01.remove();
        AbstractC50872Og9 abstractC50872Og9 = this.A02;
        AbstractMapBasedMultimap abstractMapBasedMultimap = abstractC50872Og9.A04;
        abstractMapBasedMultimap.A00--;
        abstractC50872Og9.A02();
    }

    public C59932no(final AbstractC50872Og9 this$1, Iterator delegateIterator) {
        this.A02 = this$1;
        this.A00 = this$1.A00;
        this.A01 = delegateIterator;
    }
}
