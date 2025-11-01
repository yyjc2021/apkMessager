package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MBq extends AbstractC50297OKs implements List, RandomAccess {
    public static final MC3 A00 = new MC2(MBp.A02, 0);

    public static MBq A00(Object[] objArr) {
        if (objArr.length != 0) {
            Object[] objArr2 = (Object[]) objArr.clone();
            int length = objArr2.length;
            for (int i = 0; i < length; i++) {
                if (objArr2[i] == null) {
                    throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", i));
                }
            }
            if (length != 0) {
                return new MBp(objArr2, length);
            }
        }
        return MBp.A02;
    }

    public static MBp A01(Object obj) {
        Object[] objArr = {obj};
        if (objArr[0] != null) {
            return new MBp(objArr, 1);
        }
        throw AnonymousClass001.A0R(AbstractC10760Rg.A0V("at index ", 0));
    }

    public MBq A09() {
        if (this instanceof MBm) {
            return ((MBm) this).A00;
        }
        if (size() <= 1) {
            return this;
        }
        MBm mBm = new MBm();
        mBm.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mBm;
    }

    @Override // java.util.List
    /* renamed from: A0A */
    public MBq subList(int i, int i2) {
        if (this instanceof MBo) {
            MBo mBo = (MBo) this;
            NHW.A02(i, i2, mBo.A01);
            int i3 = mBo.A00;
            return mBo.zzc.subList(i + i3, i2 + i3);
        }
        if (this instanceof MBm) {
            MBq mBq = ((MBm) this).A00;
            NHW.A02(i, i2, mBq.size());
            return mBq.subList(mBq.size() - i2, mBq.size() - i).A09();
        }
        NHW.A02(i, i2, size());
        int i4 = i2 - i;
        return i4 == size() ? this : i4 == 0 ? MBp.A02 : new MBo(this, i, i4);
    }

    @Override // java.util.List
    /* renamed from: A0B */
    public final MC3 listIterator(int i) {
        int size = size();
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException(NHW.A00(i, size, "index"));
        }
        return isEmpty() ? A00 : new MC2(this, i);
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

    @Override // p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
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
    public int indexOf(Object obj) {
        if (this instanceof MBm) {
            MBm mBm = (MBm) this;
            int iLastIndexOf = mBm.A00.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return ECF.A06(mBm.A00) - iLastIndexOf;
            }
            return -1;
        }
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (AbstractC44814L6t.A1X(obj, this, i)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (this instanceof MBm) {
            MBm mBm = (MBm) this;
            int iIndexOf = mBm.A00.indexOf(obj);
            if (iIndexOf >= 0) {
                return ECF.A06(mBm.A00) - iIndexOf;
            }
            return -1;
        }
        if (obj == null) {
            return -1;
        }
        int size = size();
        do {
            size--;
            if (size < 0) {
                return -1;
            }
        } while (!AbstractC44814L6t.A1X(obj, this, size));
        return size;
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
