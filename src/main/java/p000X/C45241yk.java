package p000X;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45241yk {
    public SparseArray A01 = new SparseArray();
    public int A00 = 0;
    public Set A02 = Collections.newSetFromMap(new IdentityHashMap());

    public static C51812Rh A00(C45241yk c45241yk, int i) {
        SparseArray sparseArray = c45241yk.A01;
        C51812Rh c51812Rh = (C51812Rh) sparseArray.get(i);
        if (c51812Rh != null) {
            return c51812Rh;
        }
        C51812Rh c51812Rh2 = new C51812Rh();
        sparseArray.put(i, c51812Rh2);
        return c51812Rh2;
    }

    public void A01() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.A01;
            if (i >= sparseArray.size()) {
                return;
            }
            ArrayList arrayList = ((C51812Rh) sparseArray.valueAt(i)).A02;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C5GW.A01(((C44C) it.next()).A0I);
            }
            arrayList.clear();
            i++;
        }
    }
}
