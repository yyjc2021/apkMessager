package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MBt extends AbstractC46505MBw {
    public static final MBt A05;
    public static final Object[] A06;
    public transient int A00;
    public transient int A01;
    public transient int A02;
    public transient Object[] A03;
    public transient Object[] A04;

    static {
        Object[] objArr = new Object[0];
        A06 = objArr;
        MBt mBt = new MBt();
        mBt.A03 = objArr;
        mBt.A00 = 0;
        mBt.A04 = objArr;
        mBt.A01 = 0;
        mBt.A02 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = mBt;
    }

    @Override // p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.A04;
        if (objArr.length == 0) {
            return false;
        }
        int iA00 = AbstractC44813L6s.A00(obj.hashCode());
        while (true) {
            int i = iA00 & this.A01;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iA00 = i + 1;
        }
    }

    @Override // p000X.AbstractC46505MBw, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.A00;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return A09().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A02;
    }
}
