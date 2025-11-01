package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.MCj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46513MCj extends AbstractC50295OKq implements List, RandomAccess {
    public static final MCo A00;

    static {
        AbstractC46513MCj abstractC46513MCj = C46512MCi.A02;
        int size = abstractC46513MCj.size();
        MCn mCn = new MCn();
        NMk.A02(0, size);
        mCn.A00 = size;
        mCn.A01 = 0;
        mCn.A02 = abstractC46513MCj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = mCn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.List
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public AbstractC46513MCj subList(int i, int i2) {
        if (!(this instanceof C46511MCh)) {
            NMk.A03(i, i2, size());
            int i3 = i2 - i;
            return i3 == size() ? this : i3 == 0 ? C46512MCi.A02 : new C46511MCh(this, i, i3);
        }
        C46511MCh c46511MCh = (C46511MCh) this;
        NMk.A03(i, i2, c46511MCh.A01);
        int i4 = c46511MCh.A00;
        return c46511MCh.zzc.subList(i + i4, i2 + i4);
    }

    @Override // java.util.List
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final MCo listIterator(int i) {
        NMk.A02(i, size());
        if (isEmpty()) {
            return A00;
        }
        int size = size();
        MCn mCn = new MCn();
        NMk.A02(i, size);
        mCn.A00 = size;
        mCn.A01 = i;
        mCn.A02 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mCn;
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC50295OKq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        Object obj2 = get(i);
                        Object obj3 = list.get(i);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    boolean zHasNext2 = it2.hasNext();
                    if (zHasNext) {
                        if (!zHasNext2 || ((next = it.next()) != (next2 = it2.next()) && (next == null || !next.equals(next2)))) {
                            break;
                        }
                    } else if (!zHasNext2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iA07 = 1;
        for (int i = 0; i < size; i++) {
            iA07 = C18N.A07(get(i), iA07 * 31);
        }
        return iA07;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj != null) {
            int size = size();
            for (int i = 0; i < size; i++) {
                if (AbstractC44814L6t.A1X(obj, this, i)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj != null) {
            int size = size();
            do {
                size--;
                if (size >= 0) {
                }
            } while (!AbstractC44814L6t.A1X(obj, this, size));
            return size;
        }
        return -1;
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }
}
