package p000X;

import android.util.SparseArray;
import java.util.HashMap;

/* loaded from: classes11.dex */
public abstract class TKU {
    public static SparseArray A00 = new SparseArray();
    public static HashMap A01;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A01 = mapA0w;
        mapA0w.put(SU6.DEFAULT, AbstractC93734aB.A10());
        A01.put(SU6.VERY_LOW, 1);
        A01.put(SU6.HIGHEST, 2);
        for (Object obj : A01.keySet()) {
            A00.append(AnonymousClass001.A01(A01.get(obj)), obj);
        }
    }

    public static int A00(SU6 su6) {
        Number number = (Number) A01.get(su6);
        if (number != null) {
            return number.intValue();
        }
        throw C18P.A0d(su6, "PriorityMapping is missing known Priority value ", AnonymousClass001.A0k());
    }
}
