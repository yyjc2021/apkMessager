package p000X;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* renamed from: X.OKs */
/* loaded from: classes9.dex */
public abstract class AbstractC50297OKs extends AbstractCollection implements Serializable {
    public static final Object[] A00 = C18N.A1Z();

    private int A04() {
        if (this instanceof MBv) {
            return ((MBv) this).A01.A04();
        }
        if (this instanceof MBt) {
            return ((MBt) this).A02;
        }
        if (this instanceof MBp) {
            return ((MBp) this).A00;
        }
        if (!(this instanceof MBo)) {
            throw AnonymousClass001.A0p();
        }
        MBo mBo = (MBo) this;
        return mBo.zzc.A05() + mBo.A00 + mBo.A01;
    }

    private int A05() {
        if (this instanceof MBv) {
            return ((MBv) this).A01.A05();
        }
        if ((this instanceof MBt) || (this instanceof MBp)) {
            return 0;
        }
        if (!(this instanceof MBo)) {
            throw AnonymousClass001.A0p();
        }
        MBo mBo = (MBo) this;
        return mBo.zzc.A05() + mBo.A00;
    }

    private int A06(Object[] objArr) {
        Object[] objArr2;
        int i;
        int i2;
        if (this instanceof MBs) {
            objArr[0] = ((MBs) this).A00;
            return 1;
        }
        if (this instanceof MBv) {
            return ((MBv) this).A01.A06(objArr);
        }
        if (this instanceof MBt) {
            MBt mBt = (MBt) this;
            objArr2 = mBt.A03;
            i = 0;
            i2 = mBt.A02;
        } else {
            if (!(this instanceof MBq)) {
                AbstractC50195OGd abstractC50195OGdA07 = A07();
                int i3 = 0;
                while (abstractC50195OGdA07.hasNext()) {
                    objArr[i3] = abstractC50195OGdA07.next();
                    i3++;
                }
                return i3;
            }
            MBq mBq = (MBq) this;
            if (!(mBq instanceof MBp)) {
                int size = mBq.size();
                for (int i4 = 0; i4 < size; i4++) {
                    objArr[i4] = mBq.get(i4);
                }
                return size;
            }
            MBp mBp = (MBp) mBq;
            objArr2 = mBp.A01;
            i = 0;
            i2 = mBp.A00;
        }
        System.arraycopy(objArr2, i, objArr, i, i2);
        return i2;
    }

    private Object[] A08() {
        if (this instanceof MBv) {
            return ((MBv) this).A01.A08();
        }
        if (this instanceof MBt) {
            return ((MBt) this).A03;
        }
        if (this instanceof MBp) {
            return ((MBp) this).A01;
        }
        if (this instanceof MBo) {
            return ((MBo) this).zzc.A08();
        }
        return null;
    }

    public AbstractC50195OGd A07() {
        if (!(this instanceof MBs)) {
            return (this instanceof MBv ? ((MBv) this).A01 : ((this instanceof MBt) || (this instanceof MBu)) ? ((AbstractC46505MBw) this).A09() : (MBq) this).listIterator(0);
        }
        Object obj = ((MBs) this).A00;
        MC1 mc1 = new MC1();
        mc1.A00 = obj;
        return mc1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract boolean contains(Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            throw null;
        }
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] objArrA08 = A08();
            if (objArrA08 != null) {
                return Arrays.copyOfRange(objArrA08, A05(), A04(), objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        A06(objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(A00);
    }
}
