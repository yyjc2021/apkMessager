package p000X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Rcy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55232Rcy extends AbstractSet {
    public final /* synthetic */ C55226Rcr A00;

    public C55232Rcy(C55226Rcr c55226Rcr) {
        this.A00 = c55226Rcr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        if (mapA03 != null) {
            return mapA03.entrySet().contains(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int iA00 = C55226Rcr.A00(c55226Rcr, entry.getKey());
        if (iA00 == -1) {
            return false;
        }
        Object[] objArr = c55226Rcr.A05;
        objArr.getClass();
        return AbstractC53271Q9x.A00(objArr[iA00], entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        return mapA03 != null ? AnonymousClass001.A12(mapA03) : new C51895PMc(c55226Rcr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        if (mapA03 != null) {
            return mapA03.entrySet().remove(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (c55226Rcr.A02 != null) {
                int i = (1 << (c55226Rcr.A00 & 31)) - 1;
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = c55226Rcr.A02;
                obj2.getClass();
                int[] iArr = c55226Rcr.A03;
                iArr.getClass();
                Object[] objArr = c55226Rcr.A04;
                objArr.getClass();
                Object[] objArr2 = c55226Rcr.A05;
                objArr2.getClass();
                int iA00 = AbstractC53269Q9v.A00(key);
                int i2 = iA00 & i;
                int iA002 = QTV.A00(obj2, i2);
                if (iA002 != 0) {
                    int i3 = i ^ (-1);
                    int i4 = iA00 & i3;
                    int i5 = -1;
                    while (true) {
                        int i6 = iA002 - 1;
                        int i7 = iArr[i6];
                        if ((i3 & i7) != i4 || !AbstractC53271Q9x.A00(key, objArr[i6]) || !AbstractC53271Q9x.A00(value, objArr2[i6])) {
                            iA002 = i7 & i;
                            if (iA002 == 0) {
                                break;
                            }
                            i5 = i6;
                        } else {
                            int i8 = i7 & i;
                            if (i5 == -1) {
                                QTV.A01(i2, i8, obj2);
                            } else {
                                iArr[i5] = (i8 & i) | (iArr[i5] & i3);
                            }
                            if (i6 != -1) {
                                c55226Rcr.A04(i6, i);
                                c55226Rcr.A01--;
                                c55226Rcr.A00 += 32;
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00.size();
    }
}
