package p000X;

import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1xT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44501xT {
    public Map A00;
    public Map A01;

    public final synchronized C52052Sj A00(C57162hE c57162hE, int i) {
        SparseArray sparseArray;
        C24750yX.A0G(c57162hE, 0);
        Map map = this.A01;
        if (map == null || (sparseArray = (SparseArray) map.get(c57162hE)) == null) {
            return null;
        }
        return (C52052Sj) sparseArray.get(i);
    }

    public final synchronized void A01() {
        Map map = this.A00;
        if (map != null) {
            map.clear();
        }
        Map map2 = this.A01;
        if (map2 != null) {
            map2.clear();
        }
    }

    public final void A02(C52052Sj c52052Sj) {
        Map map;
        synchronized (this) {
            Map map2 = this.A00;
            if (map2 == null) {
                map2 = new HashMap();
                this.A00 = map2;
            }
            if (this.A01 == null) {
                this.A01 = new HashMap();
            }
            if (map2 != null) {
                map2.put(c52052Sj.A04, c52052Sj);
            }
            C57162hE c57162hE = c52052Sj.A03;
            if (c57162hE != null && (map = this.A01) != null) {
                Object sparseArray = map.get(c57162hE);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    map.put(c57162hE, sparseArray);
                }
                ((SparseArray) sparseArray).put(c52052Sj.A02, c52052Sj);
            }
        }
    }
}
