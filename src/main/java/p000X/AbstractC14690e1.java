package p000X;

import android.util.SparseArray;

/* renamed from: X.0e1 */
/* loaded from: classes.dex */
public abstract class AbstractC14690e1 {
    public static boolean A01(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray != sparseArray2) {
            if (sparseArray != null && sparseArray2 != null && sparseArray.size() == sparseArray2.size()) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    int iKeyAt = sparseArray.keyAt(i);
                    if (sparseArray.get(iKeyAt).equals(sparseArray2.get(iKeyAt))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A02(C0SJ c0sj, C0SJ c0sj2) {
        boolean zEquals;
        if (c0sj != c0sj2) {
            int size = c0sj.size();
            if (size == c0sj2.size()) {
                for (int i = 0; i < size; i++) {
                    Object objA04 = c0sj.A04(i);
                    Object objA06 = c0sj.A06(i);
                    Object obj = c0sj2.get(objA04);
                    if (objA06 != null) {
                        zEquals = objA06.equals(obj);
                    } else if (obj == null) {
                        zEquals = c0sj2.containsKey(objA04);
                    }
                    if (zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static void A00(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0L("Null value passed to getSnapshot!");
        }
    }
}
