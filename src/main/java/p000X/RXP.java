package p000X;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class RXP implements Iterator {
    public final Collection A00;
    public final Iterator A01;
    public final /* synthetic */ AbstractC55212Rcc A02;

    public RXP(AbstractC55212Rcc abstractC55212Rcc) {
        this.A02 = abstractC55212Rcc;
        Collection collection = abstractC55212Rcc.A00;
        this.A00 = collection;
        this.A01 = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void A00() {
        AbstractC55212Rcc abstractC55212Rcc = this.A02;
        abstractC55212Rcc.A01();
        if (abstractC55212Rcc.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        A00();
        return this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        A00();
        return this.A01.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.A01.remove();
        AbstractC55212Rcc abstractC55212Rcc = this.A02;
        AbstractC51893PMa abstractC51893PMa = abstractC55212Rcc.A04;
        abstractC51893PMa.A00--;
        abstractC55212Rcc.A02();
    }

    public RXP(AbstractC55212Rcc abstractC55212Rcc, Iterator it) {
        this.A02 = abstractC55212Rcc;
        this.A00 = abstractC55212Rcc.A00;
        this.A01 = it;
    }
}
