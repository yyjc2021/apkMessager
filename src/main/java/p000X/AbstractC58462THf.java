package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;

/* renamed from: X.THf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58462THf {
    public static final Integer A00(C56410S5e c56410S5e, int i) {
        int iA00 = C56410S5e.A00(c56410S5e);
        if (iA00 != 0) {
            if (iA00 == 2) {
                return C0RG.A01;
            }
            if (iA00 == 1) {
                C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
                if (c56410S5eA01 == null) {
                    throw AnonymousClass001.A0L("ActiveParent with no focused child");
                }
                Integer numA00 = A00(c56410S5eA01, i);
                Integer num = C0RG.A00;
                if (numA00 != num) {
                    return numA00;
                }
                if (!c56410S5e.A03) {
                    c56410S5e.A03 = true;
                    try {
                        C58648TaL c58648TaLA0F = c56410S5e.A0F();
                        SZ5 sz5 = new SZ5();
                        C58647TaK c58647TaKA01 = TVU.A01(c56410S5e);
                        C56410S5e c56410S5e2 = c58647TaKA01.A04;
                        c58648TaLA0F.A09.invoke(sz5);
                        C56410S5e c56410S5e3 = c58647TaKA01.A04;
                        if (c56410S5e2 != c56410S5e3 && c56410S5e3 != null) {
                            return C0RG.A0C;
                        }
                    } finally {
                        c56410S5e.A03 = false;
                    }
                }
                return num;
            }
            if (iA00 != 3) {
                throw C18N.A16();
            }
        }
        return C0RG.A00;
    }

    public static final boolean A01(C56410S5e c56410S5e, boolean z) {
        EnumC56820SXi enumC56820SXi;
        int iA00 = C56410S5e.A00(c56410S5e);
        if (iA00 == 0) {
            ((AndroidComposeView) TVU.A05(c56410S5e)).A0a.Cvy(null);
            enumC56820SXi = EnumC56820SXi.A02;
        } else {
            if (iA00 == 2) {
                if (z) {
                    ((AndroidComposeView) TVU.A05(c56410S5e)).A0a.Cvy(null);
                    c56410S5e.A0I(EnumC56820SXi.A04, EnumC56820SXi.A05);
                }
                return z;
            }
            if (iA00 != 1) {
                if (iA00 != 3) {
                    throw C18N.A16();
                }
                return true;
            }
            C56410S5e c56410S5eA01 = TSR.A01(c56410S5e);
            if (c56410S5eA01 != null && !A01(c56410S5eA01, z)) {
                return false;
            }
            enumC56820SXi = EnumC56820SXi.A03;
        }
        c56410S5e.A0I(enumC56820SXi, EnumC56820SXi.A05);
        return true;
    }
}
