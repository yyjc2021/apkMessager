package p000X;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: X.OKr */
/* loaded from: classes9.dex */
public abstract class AbstractC50296OKr extends AbstractCollection implements Serializable {
    public static final Object[] A00 = C18N.A1Z();

    private int A00() {
        if (this instanceof C46516MCx) {
            return 0;
        }
        if (!(this instanceof C46517MCy)) {
            throw AnonymousClass001.A0p();
        }
        C46517MCy c46517MCy = (C46517MCy) this;
        return c46517MCy.zzc.A00() + c46517MCy.A00;
    }

    private int A01(Object[] objArr) {
        AbstractC46518MCz c46515MCw;
        if (this instanceof MD0) {
            c46515MCw = ((MD0) this).A00;
        } else {
            if (!(this instanceof MD1)) {
                AbstractC46518MCz abstractC46518MCz = (AbstractC46518MCz) this;
                if (abstractC46518MCz instanceof C46516MCx) {
                    C46516MCx c46516MCx = (C46516MCx) abstractC46518MCz;
                    Object[] objArr2 = c46516MCx.A01;
                    int i = c46516MCx.A00;
                    System.arraycopy(objArr2, 0, objArr, 0, i);
                    return i;
                }
                int size = abstractC46518MCz.size();
                for (int i2 = 0; i2 < size; i2++) {
                    objArr[i2] = abstractC46518MCz.get(i2);
                }
                return size;
            }
            MD1 md1 = (MD1) this;
            c46515MCw = ((MCu) md1).A00;
            if (c46515MCw == null) {
                c46515MCw = new C46515MCw(md1);
                ((MCu) md1).A00 = c46515MCw;
            }
        }
        return c46515MCw.A01(objArr);
    }

    private Object[] A02() {
        if (this instanceof C46516MCx) {
            return ((C46516MCx) this).A01;
        }
        if (this instanceof C46517MCy) {
            return ((C46517MCy) this).zzc.A02();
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
                if (this instanceof C46516MCx) {
                    iA00 = ((C46516MCx) this).A00;
                } else {
                    if (!(this instanceof C46517MCy)) {
                        throw AnonymousClass001.A0p();
                    }
                    C46517MCy c46517MCy = (C46517MCy) this;
                    iA00 = c46517MCy.zzc.A00() + c46517MCy.A00 + c46517MCy.A01;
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
