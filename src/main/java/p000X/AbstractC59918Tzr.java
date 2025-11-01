package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59918Tzr<E> extends AbstractC19080nT<E> implements InterfaceC60214UDw<E> {
    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000X.AbstractC19080nT, p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i, int i2) {
        C59917Tzq c59917Tzq = new C59917Tzq();
        c59917Tzq.A02 = this;
        c59917Tzq.A01 = i;
        C59917Tzq.A00(i, i2, size());
        c59917Tzq.A00 = i2 - i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59917Tzq;
    }
}
