package p000X;

import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.20g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C459820g implements C4JQ {
    public final Map A02 = new HashMap();
    public final Map A00 = new HashMap();
    public final Map A01 = new HashMap();

    @Override // p000X.C4JQ
    public void CdD(C45441zC c45441zC) {
        Set set = (Set) this.A02.get(c45441zC);
        if (set != null) {
            for (Pair pair : (Pair[]) set.toArray(new Pair[0])) {
                if (pair != null) {
                    C1GB c1gb = (C1GB) pair.first;
                    SparseArray sparseArray = (SparseArray) pair.second;
                    Object obj = this.A01.get(c1gb);
                    if (obj == null) {
                        continue;
                    } else {
                        if (sparseArray != null && sparseArray.size() != 0 && (obj instanceof View)) {
                            int size = sparseArray.size();
                            for (int i = 0; i < size; i++) {
                                if (sparseArray.valueAt(i) == c45441zC) {
                                    C62C.A00((View) obj, c45441zC, sparseArray.keyAt(i));
                                }
                            }
                        }
                        if (c1gb == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        C45441zC[] c45441zCArrA0j = c1gb instanceof AbstractC63432tz ? ((AbstractC63432tz) c1gb).A0j() : new C45441zC[0];
                        int length = c45441zCArrA0j.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            if (c45441zC == c45441zCArrA0j[i2]) {
                                ((AbstractC63432tz) c1gb).A0Q(i2, obj);
                            }
                        }
                    }
                }
            }
        }
    }
}
