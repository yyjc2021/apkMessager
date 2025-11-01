package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tzp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59916Tzp<E> extends AbstractC19080nT<E> implements InterfaceC60213UDv<E> {
    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection
    public boolean containsAll(Collection collection) {
        if (collection == null || !collection.isEmpty()) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
        }
        return true;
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
        C59915Tzo c59915Tzo = new C59915Tzo();
        c59915Tzo.A02 = this;
        c59915Tzo.A01 = i;
        C59915Tzo.A00(i, i2, size());
        c59915Tzo.A00 = i2 - i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59915Tzo;
    }
}
