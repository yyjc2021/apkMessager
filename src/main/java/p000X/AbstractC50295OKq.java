package p000X;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.OKq */
/* loaded from: classes9.dex */
public abstract class AbstractC50295OKq extends AbstractCollection implements Serializable {
    public static final Object[] A00 = C18N.A1Z();

    private int A00() {
        if (this instanceof C46512MCi) {
            return 0;
        }
        if (!(this instanceof C46511MCh)) {
            throw AnonymousClass001.A0p();
        }
        C46511MCh c46511MCh = (C46511MCh) this;
        return c46511MCh.zzc.A00() + c46511MCh.A00;
    }

    private int A01(Object[] objArr) {
        AbstractC46513MCj mCg;
        if (this instanceof MCk) {
            mCg = ((MCk) this).A00;
        } else {
            if (!(this instanceof MCl)) {
                AbstractC46513MCj abstractC46513MCj = (AbstractC46513MCj) this;
                if (abstractC46513MCj instanceof C46512MCi) {
                    C46512MCi c46512MCi = (C46512MCi) abstractC46513MCj;
                    Object[] objArr2 = c46512MCi.A01;
                    int i = c46512MCi.A00;
                    System.arraycopy(objArr2, 0, objArr, 0, i);
                    return i;
                }
                int size = abstractC46513MCj.size();
                for (int i2 = 0; i2 < size; i2++) {
                    objArr[i2] = abstractC46513MCj.get(i2);
                }
                return size;
            }
            MCl mCl = (MCl) this;
            mCg = ((MCm) mCl).A00;
            if (mCg == null) {
                mCg = new MCg(mCl);
                ((MCm) mCl).A00 = mCg;
            }
        }
        return mCg.A01(objArr);
    }

    private Object[] A02() {
        if (this instanceof C46512MCi) {
            return ((C46512MCi) this).A01;
        }
        if (this instanceof C46511MCh) {
            return ((C46511MCh) this).zzc.A02();
        }
        return null;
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

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        int iA00;
        if (objArr == null) {
            throw null;
        }
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] objArrA02 = A02();
            if (objArrA02 != null) {
                int iA002 = A00();
                if (this instanceof C46512MCi) {
                    iA00 = ((C46512MCi) this).A00;
                } else {
                    if (!(this instanceof C46511MCh)) {
                        throw AnonymousClass001.A0p();
                    }
                    C46511MCh c46511MCh = (C46511MCh) this;
                    iA00 = c46511MCh.zzc.A00() + c46511MCh.A00 + c46511MCh.A01;
                }
                return Arrays.copyOfRange(objArrA02, iA002, iA00, objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        A01(objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(A00);
    }
}
