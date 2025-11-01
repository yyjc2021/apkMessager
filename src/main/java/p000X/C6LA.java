package p000X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6LA */
/* loaded from: classes4.dex */
public final class C6LA extends S0Q {

    @Deprecated
    public static final C6LA A0G;
    public static final C6LA A0H;
    public final SparseArray A00;
    public final SparseBooleanArray A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    static {
        C6LA c6la = new C6LA(new C6LC());
        A0H = c6la;
        A0G = c6la;
    }

    public C6LA(C6LC c6lc) {
        super(c6lc);
        this.A0E = c6lc.A0C;
        this.A08 = c6lc.A06;
        this.A09 = c6lc.A07;
        this.A07 = c6lc.A05;
        this.A0B = c6lc.A09;
        this.A04 = c6lc.A02;
        this.A05 = c6lc.A03;
        this.A02 = c6lc.A00;
        this.A03 = c6lc.A01;
        this.A0A = c6lc.A08;
        this.A0D = c6lc.A0B;
        this.A0F = c6lc.A0D;
        this.A06 = c6lc.A04;
        this.A00 = c6lc.A0E;
        this.A01 = c6lc.A0F;
        this.A0C = c6lc.A0A;
    }

    @Override // p000X.S0Q
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6LA c6la = (C6LA) obj;
                if (super.equals(c6la) && this.A0E == c6la.A0E && this.A08 == c6la.A08 && this.A09 == c6la.A09 && this.A07 == c6la.A07 && this.A0B == c6la.A0B && this.A04 == c6la.A04 && this.A05 == c6la.A05 && this.A02 == c6la.A02 && this.A03 == c6la.A03 && this.A0A == c6la.A0A && this.A0D == c6la.A0D && this.A0F == c6la.A0F && this.A06 == c6la.A06) {
                    SparseBooleanArray sparseBooleanArray = this.A01;
                    SparseBooleanArray sparseBooleanArray2 = c6la.A01;
                    int size = sparseBooleanArray.size();
                    if (sparseBooleanArray2.size() == size) {
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                SparseArray sparseArray = this.A00;
                                SparseArray sparseArray2 = c6la.A00;
                                int size2 = sparseArray.size();
                                if (sparseArray2.size() == size2) {
                                    for (int i2 = 0; i2 < size2; i2++) {
                                        int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                        if (iIndexOfKey >= 0) {
                                            Map map = (Map) sparseArray.valueAt(i2);
                                            Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                            if (map2.size() == map.size()) {
                                                Iterator itA12 = AnonymousClass001.A12(map);
                                                while (itA12.hasNext()) {
                                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                    Object key = entryA13.getKey();
                                                    if (!map2.containsKey(key) || !AbstractC57752iI.A00(entryA13.getValue(), map2.get(key))) {
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.S0Q
    public int hashCode() {
        return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.A0E ? 1 : 0)) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A0B ? 1 : 0)) * 31) + (this.A04 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A0A ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31) + (this.A0F ? 1 : 0)) * 31) + (this.A06 ? 1 : 0);
    }
}
