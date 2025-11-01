package p000X;

import java.util.List;

/* renamed from: X.HeF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36845HeF {
    public static final C36845HeF A00 = new C36845HeF();

    public static final void A00(HTZ htz, InterfaceC44375Kvd interfaceC44375Kvd, int i) {
        C24750yX.A0G(htz, 0);
        C36538HXr c36538HXr = HYU.A01;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(Integer.valueOf(i));
        try {
            A00.A01(htz, interfaceC44375Kvd);
        } finally {
            c36538HXr.A02(objA01);
        }
    }

    private final boolean A01(HTZ htz, InterfaceC44375Kvd interfaceC44375Kvd) {
        if (!interfaceC44375Kvd.DL2(htz)) {
            HY8 hy8A00 = AbstractC36539HXs.A00();
            int i = htz.A05;
            for (int i2 : hy8A00.BGb(i)) {
                HTZ htzB0l = htz.B0l(i2);
                if (htzB0l == null || !A01(htzB0l, interfaceC44375Kvd)) {
                }
            }
            int[] iArrB6T = hy8A00.B6T(i);
            for (int i3 : iArrB6T) {
                List listAeZ = htz.AeZ(i3);
                C24750yX.A0C(listAeZ);
                int size = listAeZ.size();
                for (int i4 = 0; i4 < size; i4++) {
                    HTZ htz2 = (HTZ) listAeZ.get(i4);
                    if (htz2 != null && A01(htz2, interfaceC44375Kvd)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
