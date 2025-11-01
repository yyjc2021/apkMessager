package p000X;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.TzS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59894TzS extends AbstractCollection implements Serializable {
    public static final Object[] A00 = C18N.A1Z();

    private int A00() {
        if (this instanceof SS2) {
            return 0;
        }
        if (!(this instanceof SS3)) {
            throw AnonymousClass001.A0p();
        }
        SS3 ss3 = (SS3) this;
        return ss3.zzc.A00() + ss3.A00;
    }

    private int A01(Object[] objArr) {
        SS4 ss1;
        if (this instanceof SS5) {
            ss1 = ((SS5) this).A00;
        } else {
            if (!(this instanceof SS6)) {
                SS4 ss4 = (SS4) this;
                if (ss4 instanceof SS2) {
                    SS2 ss2 = (SS2) ss4;
                    Object[] objArr2 = ss2.A01;
                    int i = ss2.A00;
                    System.arraycopy(objArr2, 0, objArr, 0, i);
                    return i;
                }
                int size = ss4.size();
                for (int i2 = 0; i2 < size; i2++) {
                    objArr[i2] = ss4.get(i2);
                }
                return size;
            }
            SS6 ss6 = (SS6) this;
            ss1 = ((SS7) ss6).A00;
            if (ss1 == null) {
                ss1 = new SS1(ss6);
                ((SS7) ss6).A00 = ss1;
            }
        }
        return ss1.A01(objArr);
    }

    private Object[] A02() {
        if (this instanceof SS2) {
            return ((SS2) this).A01;
        }
        if (this instanceof SS3) {
            return ((SS3) this).zzc.A02();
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
                if (this instanceof SS2) {
                    iA00 = ((SS2) this).A00;
                } else {
                    if (!(this instanceof SS3)) {
                        throw AnonymousClass001.A0p();
                    }
                    SS3 ss3 = (SS3) this;
                    iA00 = ss3.zzc.A00() + ss3.A00 + ss3.A01;
                }
                return Arrays.copyOfRange(objArrA02, iA002, iA00, objArr.getClass());
            }
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), size);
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
