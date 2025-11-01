package p000X;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* renamed from: X.OKp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC50294OKp extends AbstractCollection implements Serializable {
    public static final Object[] A00 = C18N.A1Z();

    private int A01() {
        if (this instanceof MCY) {
            return 0;
        }
        MCZ mcz = (MCZ) this;
        return mcz.zzc.A01() + mcz.A00;
    }

    private Object[] A02() {
        return this instanceof MCY ? ((MCY) this).A01 : ((MCZ) this).zzc.A02();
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
        int iA01;
        if (objArr == null) {
            throw null;
        }
        int size = size();
        int length = objArr.length;
        if (length < size) {
            Object[] objArrA02 = A02();
            if (objArrA02 != null) {
                int iA012 = A01();
                if (this instanceof MCY) {
                    iA01 = ((MCY) this).A00;
                } else {
                    MCZ mcz = (MCZ) this;
                    iA01 = mcz.zzc.A01() + mcz.A00 + mcz.A01;
                }
                return Arrays.copyOfRange(objArrA02, iA012, iA01, objArr.getClass());
            }
            if (length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        } else if (length > size) {
            objArr[size] = null;
        }
        AbstractC46508MCa abstractC46508MCa = (AbstractC46508MCa) this;
        if (abstractC46508MCa instanceof MCY) {
            MCY mcy = (MCY) abstractC46508MCa;
            System.arraycopy(mcy.A01, 0, objArr, 0, mcy.A00);
        } else {
            int size2 = abstractC46508MCa.size();
            for (int i = 0; i < size2; i++) {
                objArr[i] = abstractC46508MCa.get(i);
            }
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(A00);
    }
}
