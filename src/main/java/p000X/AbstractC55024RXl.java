package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.RXl */
/* loaded from: classes10.dex */
public abstract class AbstractC55024RXl<E> implements Set<E>, C0SI {
    public AbstractC53767Qaf A00;

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return ((C51395OsR) this).A00.A08(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C51394OsQ c51394OsQ = ((C51395OsR) this).A00;
        int i = c51394OsQ.A01;
        for (E e : collection) {
            int iA01 = C51394OsQ.A01(c51394OsQ, e);
            int iA04 = AbstractC53767Qaf.A04(c51394OsQ, e, iA01);
            c51394OsQ.A02 = iA01;
            if (c51394OsQ.A03 == iA04) {
                c51394OsQ.A03 = iA01;
            }
        }
        return i != c51394OsQ.A01;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        ((C51395OsR) this).A00.A06();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.A00.A05(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.A00.A05(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((AbstractC55024RXl) obj).A00);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.A00.A01 == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new RXW((C51395OsR) this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return ((C51395OsR) this).A00.A09(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0079, code lost:
    
        if (((r16 & ((r16 ^ (-1)) << 6)) & (-9187201950435737472L)) != 0) goto L57;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C51394OsQ c51394OsQ = ((C51395OsR) this).A00;
        int i = c51394OsQ.A01;
        for (E e : collection) {
            int i2 = 0;
            int iA03 = AnonymousClass001.A03(e) * (-862048943);
            int i3 = iA03 ^ (iA03 << 16);
            int i4 = i3 & StringTreeSet.OFFSET_BASE_ENCODING;
            int i5 = ((AbstractC53767Qaf) c51394OsQ).A00;
            int i6 = i3 >>> 7;
            while (true) {
                int i7 = i6 & i5;
                long jA06 = C18Q.A06(c51394OsQ.A04, i7);
                long j = (i4 * 72340172838076673L) ^ jA06;
                long j2 = (j ^ (-1)) & (j - 72340172838076673L);
                long j3 = -9187201950435737472L;
                while (true) {
                    j2 &= j3;
                    if (j2 == 0) {
                        break;
                    }
                    int iA01 = C18Q.A01(j2, i7, i5);
                    if (!C24750yX.areEqual(c51394OsQ.A06[iA01], e)) {
                        j3 = j2 - 1;
                    } else if (iA01 >= 0) {
                        c51394OsQ.A07(iA01);
                    }
                }
                i2 += 8;
                i6 = i7 + i2;
            }
        }
        return i != c51394OsQ.A01;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        return ((C51395OsR) this).A00.A0A(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.A00.A01;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return C24750yX.A0X(this, objArr);
    }

    public String toString() {
        return this.A00.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return C04q.A00(this);
    }
}
