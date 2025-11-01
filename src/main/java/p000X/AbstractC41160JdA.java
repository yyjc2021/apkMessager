package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JdA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41160JdA {
    public static final C273418w A00 = C273518x.A00(67668);

    public static final Object A00(C44871L9k c44871L9k) {
        Integer num;
        Object objA00 = c44871L9k.A00();
        C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA00;
        Object objA02 = c44871L9k.A02(1);
        C24750yX.A0K(objA02, AbstractC44809L6o.A00(3));
        List list = (List) objA02;
        int iHashCode = str.hashCode();
        if (iHashCode != -1149187101) {
            if (iHashCode != -368591510) {
                if (iHashCode == 79219778 && str.equals("START")) {
                    num = C0RG.A00;
                    C476427v c476427v = (C476427v) C273418w.A0D(A00);
                    C24750yX.A0H(num, 1, list);
                    K5R k5r = new K5R();
                    k5r.A00 = num;
                    k5r.A01 = list;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c476427v.A03(k5r);
                }
            } else if (str.equals("FAILURE")) {
                num = C0RG.A0C;
                C476427v c476427v2 = (C476427v) C273418w.A0D(A00);
                C24750yX.A0H(num, 1, list);
                K5R k5r2 = new K5R();
                k5r2.A00 = num;
                k5r2.A01 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c476427v2.A03(k5r2);
            }
        } else if (str.equals("SUCCESS")) {
            num = C0RG.A01;
            C476427v c476427v22 = (C476427v) C273418w.A0D(A00);
            C24750yX.A0H(num, 1, list);
            K5R k5r22 = new K5R();
            k5r22.A00 = num;
            k5r22.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c476427v22.A03(k5r22);
        }
        return null;
    }
}
