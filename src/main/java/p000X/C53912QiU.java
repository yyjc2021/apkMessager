package p000X;

import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: X.QiU */
/* loaded from: classes10.dex */
public final class C53912QiU {
    public float A00;
    public InterfaceC55982Rti A01;
    public InterfaceC55858RrB A02;
    public C54356R2d A03;
    public QFP A04;
    public C53555QNv A05;
    public C8F9 A06;
    public HashMap A07;
    public HashMap A08;
    public boolean A09;

    public static C52869Pup A00(C53912QiU c53912QiU, Object obj) {
        return (C52869Pup) c53912QiU.A07.get(obj);
    }

    public static final R70 A01(C53912QiU c53912QiU, int i) {
        R70 r70 = (R70) c53912QiU.A05.A00.get(i);
        if (r70 != null) {
            return r70;
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A02(C52869Pup c52869Pup, C53912QiU c53912QiU) {
        R70 r70A01 = A01(c53912QiU, c52869Pup.A00);
        int i = c52869Pup.A01;
        R71 r71 = c52869Pup.A03;
        SparseArray sparseArray = r70A01.A02;
        if (r71 != null) {
            sparseArray.put(i, r71);
        } else {
            sparseArray.remove(i);
            r70A01.A05.A04(AbstractC10760Rg.A0V("element_", i));
        }
    }

    public final C54356R2d A03(String str) {
        if (str.equals("-1")) {
            return this.A03;
        }
        C52869Pup c52869PupA00 = A00(this, str);
        if (c52869PupA00 != null) {
            return c52869PupA00.A02;
        }
        return null;
    }

    public final R71 A04(String str) {
        C52869Pup c52869PupA00 = A00(this, str);
        if (c52869PupA00 != null) {
            return c52869PupA00.A03;
        }
        return null;
    }
}
