package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JOA {
    public Object[] A00;

    public static JOA A00(List list) {
        ArrayList arrayListA0r = C18O.A0r(list);
        for (Object objValueOf : list) {
            if ((objValueOf instanceof Double) || (objValueOf instanceof Float)) {
                objValueOf = Integer.valueOf(((Number) objValueOf).intValue());
            }
            arrayListA0r.add(objValueOf);
        }
        Object[] array = arrayListA0r.toArray();
        JOA joa = new JOA();
        joa.A00 = array;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return joa;
    }
}
